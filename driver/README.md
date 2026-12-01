# driver: patched Rocket UniJDBC

Rocket's `uni-jdbc-2.161.2.jar`, with Sterling fixes, repackaged as the OSGi bundle `com.rs.u2.jdbc`.

## Layout

| Path | What it is |
|---|---|
| `vendor/uni-jdbc-2.161.2.jar` | Stock Rocket jar, the base of every build. SHA-256 pinned in `build.ps1`. Do not replace it casually. |
| `src/` | **The patched classes.** Only these are compiled. Everything else comes from the vendor jar unchanged. |
| `reference/` | Clean JD-GUI decompile of the stock jar (read-only, never compiled). The starting point for new patches and the baseline for `git diff --no-index reference src`. |
| `osgi/MANIFEST.template.mf` | The jar manifest (OSGi headers + build provenance). |
| `resources/` | Non-class files added to the jar. Currently `META-INF/services/java.sql.Driver`, so `DriverManager` auto-registers the driver outside OSGi (CF10, plain Java). The build refuses a resource that would overwrite a stock entry. |
| `tools/VerifyJar.java` | Offline verifier run by every build. |
| `test/live/` | Manual JDBC tests and the in-engine `test-driver.cfm` page, against a real UniVerse (writes data: see its README). |
| `docs/traces/` | Driver trace logs from the CF10 vs Lucee 7 isolation-level investigation (July 2026). |

## Why an overlay build

The source is decompiled, and JD-GUI output does not recompile as a whole (it has artefacts such as
`this;` statements and methods it could not decompile). So the build compiles **only** `src/` against
the stock jar, then replaces those classes (and all their inner classes) in a copy of the stock jar.
Every class not in `src/` stays byte-identical to Rocket's.

The risk with an overlay is signature drift: an unpatched stock class calling a method in a patched
class whose signature changed during decompile or editing. javac cannot catch that, because the stock
classes are never recompiled. `VerifyJar` does. It walks the constant pool of every class in the jar
and resolves every field, method and constructor reference between jar classes. (Tested: changing the
`UniJDBCStatementImpl` constructor signature compiles cleanly but fails verification, because stock
`UniJDBCPreparedStatementImpl` calls it.)

`VerifyJar` also checks the OSGi headers, checks that every compiled class is in the jar byte-for-byte,
loads all classes in an isolated loader, and checks that the driver accepts `jdbc:rs-u2` URLs. No
database connection is made.

## Building

```powershell
.\driver\build.ps1                 # version from ..\VERSION, output to ..\dist\<version>\
.\driver\build.ps1 -Force          # rebuild an existing version
.\driver\build.ps1 -JdkHome 'C:\Program Files\Eclipse Adoptium\jdk-8.0.514.1-hotspot'
```

Normally you run the root `build.ps1` instead, which also packages the Lucee extension.

## Patching a class

1. Copy the class from `reference/` to the same package path under `src/`:

   ```powershell
   Copy-Item driver\reference\com\rs\u2\jdbc\UniJDBCFoo.java driver\src\com\rs\u2\jdbc\
   ```

   Commit that copy unchanged first, so the patch itself shows up as a clean diff.
2. Fix whatever JD-GUI artefacts stop it compiling (look for `this;`, `// Byte code:` blocks, and
   boolean/int slot confusion). Comment each repair with `// JD-Core artifact repair:`.
3. Make the change. Comment why, not just what. Keep the `/* NNN */` line markers. They map back to
   the vendor line numbers in stack traces.
4. `.\build.ps1 -Force -Test`.

Do not reformat these files. The decompiled layout and trailing whitespace are kept so diffs against
`reference/` stay readable (`.editorconfig` and `.vscode/settings.json` turn off trimming and
format-on-save for them).

## Patches in this build

All 14 patched classes produce bytecode identical to the last hand-built jar
(`C:\u2jdbc\com.rs.u2.jdbc-1.0.1.jar`, 2026-07-14). This was confirmed with `javap -c -p` when the
project was consolidated.

| Class | Change |
|---|---|
| `UniJDBCStatementImpl` | **Result-drain fix**: `getUpdateCount()` returns -1 once the result is a ResultSet, so CF/Lucee's drain loop ends instead of hanging after UPDATE/INSERT/DELETE. Cursor for DML closed immediately (no lingering server-side lock). `close()` is idempotent. |
| `UniJDBCConnectionImpl` | Rollback of the pending transaction on close. JDBC 4 `close()`/`isValid()` semantics. `finalize()` no longer silently swallows close failures. Mutex wait method reconstructed from bytecode (JD-Core could not decompile it). Exposes the Cfg and DeciConfig for the ports below. |
| `UniJDBCResultSetImpl` | `close()` on a closed ResultSet is a no-op (JDBC 4). |
| `UniJDBCDatabaseMetaData` | `getDefaultTransactionIsolation()` reported READ_COMMITTED (a lie: UV sessions start at 0). CF10 reset every pooled connection to it, so UV took read locks during SELECT scans and aborted with 1502 on any locked record. |
| `UniJDBCConnectionCfg`, `UniJDBCProtocolU2Impl` | **`pinisolation` URL property** (0, 1, 2, 4 or 8): pins the session isolation and ignores `setTransactionIsolation()` calls. For CF10, whose JRun pool hard-codes READ_COMMITTED. Plus JD-Core artefact repairs (int/boolean slot confusion on the wire). |
| `UniJDBCDATE`, `UniJDBCTIME`, `UniJDBCDateTime`, `UniJDBCDateFormatter` (new) | Calendar variants of `getDate`/`getTime`/`getTimestamp` and cross-type conversions (the vendor threw "Can not convert to : Date object", which broke Lucee's DateCast). `convertDateFormat` property ported from 5.4.3.1000. |
| `UniJDBCBaseDecimal`, `UniJDBCConnection` | `DeciConfig` locale decimal separator, ported from 5.4.3.1000. |
| `UniRPCSocket` | Hardened against races and double-close under load (ported from 5.4.3.1000). |
| `UniJDBCSqliConnReUsableConnection` | Refresh failures on return-to-pool are reported to the pool listener, so stale or lock-holding connections get evicted. |

## Connection URL

```
jdbc:rs-u2://<host>:<port>/<account>;dbmstype=UNIVERSE;user=..;password=..[;clientencoding=Cp1252][;pinisolation=0][;tracelevel=5;tracefile=C:/path/trace.log]
```

The account goes after `/`, and options are separated with `;` (not `?` or `&`). Port 31438 is the `udcs` default.

## Manifest notes

The jar manifest was rebuilt from scratch when the project was consolidated. Compared with the
hand-made 1.0.1 manifest:

- **Dropped `Main-Class: com.rs.u2.UniJDBCDriver`.** That class does not exist.
- **Dropped `Provide-Capability: osgi.service;objectClass=org.osgi.service.jdbc.DataSourceFactory`.**
  The jar registers no such service. Lucee resolves the driver by `bundleName`/`bundleVersion` + class
  name, and the Lucee integration test confirms that still works.
- Dropped the misspelled `Bundle-Descriptiona`. Added `X-Hawser-*` provenance headers (base jar hash,
  git commit, build time, JDK).

## Upstream

`C:\U2\UniDK\jdbc\lib\uni-jdbc-5.4.3.1000.jar` is a newer Rocket release. Several patches here were
ported from it. Moving the base to 5.4.3 would be a separate project: re-decompile, re-apply the
patches, re-test.
