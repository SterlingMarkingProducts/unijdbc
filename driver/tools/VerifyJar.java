import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Driver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

/**
 * Offline gate for the overlaid driver jar. No database connection is made.
 *
 * Usage: java -cp <dir-of-this-class> VerifyJar <jar> <expectedVersion> [<patchedClassesDir>]
 *
 * Checks:
 *  1. OSGi manifest headers (symbolic name, version, exports).
 *  2. Every class compiled from driver/src is in the jar byte-for-byte (overlay worked).
 *  3. Every class in the jar loads in an isolated class loader.
 *  4. Linkage: every field/method/constructor reference from any class in the jar to a
 *     class in the jar resolves (name + descriptor, walking supertypes). This is what
 *     catches a stock class calling a method whose signature drifted in a patched class.
 *  5. The driver class registers and accepts jdbc:rs-u2 URLs.
 *
 * Exit code 0 = pass, 1 = failures (listed), 2 = usage error.
 */
public class VerifyJar {
  private static final List<String> failures = new ArrayList<>();

  public static void main(String[] args) throws Exception {
    if (args.length < 2) {
      System.err.println("usage: VerifyJar <jar> <expectedVersion> [<patchedClassesDir>]");
      System.exit(2);
    }
    File jarFile = new File(args[0]);
    String expectedVersion = args[1];
    Path patchedDir = args.length > 2 ? Paths.get(args[2]) : null;

    Set<String> jarClasses = new TreeSet<>();
    try (JarFile jar = new JarFile(jarFile)) {
      checkManifest(jar, expectedVersion);
      for (Enumeration<JarEntry> e = jar.entries(); e.hasMoreElements();) {
        String n = e.nextElement().getName();
        if (n.endsWith(".class")) jarClasses.add(n.substring(0, n.length() - 6));
      }
      if (patchedDir != null) checkOverlay(jar, patchedDir);

      URLClassLoader cl = new URLClassLoader(new URL[] {jarFile.toURI().toURL()},
          ClassLoader.getSystemClassLoader().getParent());
      int loaded = 0;
      for (String c : jarClasses) {
        try {
          Class.forName(c.replace('/', '.'), false, cl);
          loaded++;
        } catch (Throwable t) {
          fail("load " + c + ": " + t);
        }
      }
      System.out.println("Loaded " + loaded + "/" + jarClasses.size() + " classes");

      int refs = 0;
      for (String c : jarClasses) {
        refs += checkLinkage(jar, c, jarClasses, cl);
      }
      System.out.println("Checked " + refs + " intra-jar member references");

      checkDriver(cl);
      checkServiceEntry(jar, cl);
    }

    if (failures.isEmpty()) {
      System.out.println("PASS");
      System.exit(0);
    }
    System.out.println("FAIL (" + failures.size() + "):");
    for (String f : failures) System.out.println("  " + f);
    System.exit(1);
  }

  private static void fail(String msg) {
    failures.add(msg);
  }

  private static void checkManifest(JarFile jar, String expectedVersion) throws IOException {
    Attributes a = jar.getManifest().getMainAttributes();
    expect(a, "Bundle-SymbolicName", "com.rs.u2.jdbc");
    expect(a, "Bundle-Version", expectedVersion);
    expect(a, "Bundle-ManifestVersion", "2");
    String exports = a.getValue("Export-Package");
    if (exports == null || !Arrays.asList(exports.split(",")).containsAll(Arrays.asList("com.rs.u2.jdbc", "com.rs.u2.jdbcx"))) {
      fail("manifest Export-Package must include com.rs.u2.jdbc and com.rs.u2.jdbcx, got: " + exports);
    }
    System.out.println("Manifest: " + a.getValue("Bundle-SymbolicName") + " " + a.getValue("Bundle-Version"));
  }

  private static void expect(Attributes a, String key, String want) {
    String got = a.getValue(key);
    if (!want.equals(got)) fail("manifest " + key + ": expected '" + want + "', got '" + got + "'");
  }

  private static void checkOverlay(JarFile jar, Path dir) throws IOException {
    List<Path> files = new ArrayList<>();
    try (Stream<Path> s = Files.walk(dir)) {
      s.filter(p -> p.toString().endsWith(".class")).forEach(files::add);
    }
    for (Path p : files) {
      String entry = dir.relativize(p).toString().replace('\\', '/');
      JarEntry je = jar.getJarEntry(entry);
      if (je == null) {
        fail("overlay: " + entry + " missing from jar");
        continue;
      }
      if (!Arrays.equals(Files.readAllBytes(p), readAll(jar.getInputStream(je)))) {
        fail("overlay: " + entry + " in jar differs from compiled class");
      }
    }
    System.out.println("Overlay: " + files.size() + " patched classes present and identical");
  }

  // ---- constant pool linkage check ------------------------------------------------

  private static int checkLinkage(JarFile jar, String cls, Set<String> jarClasses, ClassLoader cl) throws IOException {
    byte[] bytes = readAll(jar.getInputStream(jar.getJarEntry(cls + ".class")));
    DataInputStream in = new DataInputStream(new java.io.ByteArrayInputStream(bytes));
    if (in.readInt() != 0xCAFEBABE) {
      fail(cls + ": bad magic");
      return 0;
    }
    in.readUnsignedShort();
    in.readUnsignedShort();
    int count = in.readUnsignedShort();
    int[] tag = new int[count];
    String[] utf = new String[count];
    int[] a = new int[count];
    int[] b = new int[count];
    for (int i = 1; i < count; i++) {
      int t = in.readUnsignedByte();
      tag[i] = t;
      switch (t) {
        case 1: utf[i] = in.readUTF(); break;
        case 3: case 4: in.readInt(); break;
        case 5: case 6: in.readLong(); i++; break;
        case 7: case 8: case 16: case 19: case 20: a[i] = in.readUnsignedShort(); break;
        case 9: case 10: case 11: case 12: case 17: case 18:
          a[i] = in.readUnsignedShort();
          b[i] = in.readUnsignedShort();
          break;
        case 15: in.readUnsignedByte(); in.readUnsignedShort(); break;
        default:
          fail(cls + ": unknown constant pool tag " + t + " at " + i);
          return 0;
      }
    }
    int checked = 0;
    for (int i = 1; i < count; i++) {
      if (tag[i] != 9 && tag[i] != 10 && tag[i] != 11) continue;
      String owner = utf[a[a[i]]];
      if (owner.startsWith("[") || !jarClasses.contains(owner)) continue;
      String name = utf[a[b[i]]];
      String desc = utf[b[b[i]]];
      checked++;
      try {
        Class<?> oc = Class.forName(owner.replace('/', '.'), false, cl);
        boolean ok = tag[i] == 9 ? hasField(oc, name, desc) : hasMethod(oc, name, desc);
        if (!ok) fail("link " + cls + " -> " + owner + "." + name + desc + " not found");
      } catch (Throwable t) {
        fail("link " + cls + " -> " + owner + "." + name + desc + ": " + t);
      }
    }
    return checked;
  }

  private static boolean hasField(Class<?> c, String name, String desc) {
    for (Class<?> k : supertypes(c)) {
      for (Field f : k.getDeclaredFields()) {
        if (f.getName().equals(name) && descriptor(f.getType()).equals(desc)) return true;
      }
    }
    return false;
  }

  private static boolean hasMethod(Class<?> c, String name, String desc) {
    if (name.equals("<init>")) {
      for (Constructor<?> k : c.getDeclaredConstructors()) {
        if (methodDescriptor(k.getParameterTypes(), void.class).equals(desc)) return true;
      }
      return false;
    }
    if (name.equals("<clinit>")) return true;
    for (Class<?> k : supertypes(c)) {
      for (Method m : k.getDeclaredMethods()) {
        if (m.getName().equals(name) && methodDescriptor(m.getParameterTypes(), m.getReturnType()).equals(desc)) return true;
      }
    }
    return false;
  }

  private static List<Class<?>> supertypes(Class<?> c) {
    List<Class<?>> out = new ArrayList<>();
    Set<Class<?>> seen = new HashSet<>();
    List<Class<?>> queue = new ArrayList<>();
    queue.add(c);
    while (!queue.isEmpty()) {
      Class<?> k = queue.remove(0);
      if (k == null || !seen.add(k)) continue;
      out.add(k);
      queue.add(k.getSuperclass());
      queue.addAll(Arrays.asList(k.getInterfaces()));
    }
    if (c.isInterface()) out.add(Object.class);
    return out;
  }

  private static String methodDescriptor(Class<?>[] params, Class<?> ret) {
    StringBuilder sb = new StringBuilder("(");
    for (Class<?> p : params) sb.append(descriptor(p));
    return sb.append(')').append(descriptor(ret)).toString();
  }

  private static String descriptor(Class<?> c) {
    if (c.isArray()) return "[" + descriptor(c.getComponentType());
    if (c == void.class) return "V";
    if (c == boolean.class) return "Z";
    if (c == byte.class) return "B";
    if (c == char.class) return "C";
    if (c == short.class) return "S";
    if (c == int.class) return "I";
    if (c == long.class) return "J";
    if (c == float.class) return "F";
    if (c == double.class) return "D";
    return "L" + c.getName().replace('.', '/') + ";";
  }

  // ---- driver smoke test -----------------------------------------------------------

  private static void checkDriver(ClassLoader cl) {
    try {
      Class<?> dc = Class.forName("com.rs.u2.jdbc.UniJDBCDriver", true, cl);
      Driver d = (Driver) dc.getDeclaredConstructor().newInstance();
      String good = "jdbc:rs-u2://localhost:31438/TEST;dbmstype=UNIVERSE";
      if (!d.acceptsURL(good)) fail("driver does not accept " + good);
      if (d.acceptsURL("jdbc:mysql://localhost/x")) fail("driver accepts a foreign URL");
      System.out.println("Driver: " + dc.getName() + " " + d.getMajorVersion() + "." + d.getMinorVersion()
          + ", acceptsURL ok");
    } catch (Throwable t) {
      fail("driver smoke test: " + t);
    }
  }

  // META-INF/services/java.sql.Driver lets DriverManager auto-register the driver outside OSGi
  // (CF10, plain Java). It must name exactly the driver class, and that class must be a Driver.
  private static void checkServiceEntry(JarFile jar, ClassLoader cl) throws IOException {
    String entry = "META-INF/services/java.sql.Driver";
    JarEntry e = jar.getJarEntry(entry);
    if (e == null) {
      fail(entry + " missing");
      return;
    }
    String text = new String(readAll(jar.getInputStream(e)), "UTF-8").trim();
    if (!"com.rs.u2.jdbc.UniJDBCDriver".equals(text)) {
      fail(entry + ": expected com.rs.u2.jdbc.UniJDBCDriver, got '" + text + "'");
      return;
    }
    try {
      if (!Driver.class.isAssignableFrom(Class.forName(text, false, cl))) fail(entry + ": " + text + " is not a java.sql.Driver");
      else System.out.println("Service entry: " + entry + " -> " + text);
    } catch (Throwable t) {
      fail(entry + ": " + t);
    }
  }

  private static byte[] readAll(InputStream in) throws IOException {
    try (InputStream i = in) {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buf = new byte[8192];
      int n;
      while ((n = i.read(buf)) > 0) out.write(buf, 0, n);
      return out.toByteArray();
    }
  }
}
