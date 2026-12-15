# lucee-extension: "Universe" Lucee extension

Packages the driver jar as `universe-<version>.lex`.

## Contents of the .lex

| Entry | Source |
|---|---|
| `META-INF/MANIFEST.MF` | `src/META-INF/MANIFEST.template.mf` (`@VERSION@`, `@BUILD_DATE@`, `@GIT@` filled in) |
| `META-INF/logo.png` | `src/META-INF/logo.png` (`logo.svg` is the editable source) |
| `context/admin/dbdriver/U2.cfc` | `src/context/admin/dbdriver/U2.cfc`: the "Universe" type in the Lucee admin datasource form, with the Client Encoding, Max Fetch Buffer, Max Fetch Columns and Pin Isolation fields |
| `jars/com.rs.u2.jdbc-<version>.jar` | the driver from `dist\<version>\` |

## Identity rules

- `id: "269E0BEE-614F-40D4-8F2940613E5FFF01"` is permanent. It was recovered from the original
  2022-03-21 install. If it changes, Lucee installs a second extension instead of updating this one.
- `version`, the `bundleVersion` in the `jdbc:` descriptor, and the jar's `Bundle-Version` are always
  the same number (from `VERSION`). `build.ps1` refuses to package a jar whose `Bundle-Version` differs.
  The 1.0.2 extension broke this rule: extension 1.0.2 carried bundle 1.0.1. Re-using a bundle version
  for changed code is how Felix ends up serving a cached old bundle.

## Building

```powershell
.\lucee-extension\build.ps1        # needs dist\<version>\com.rs.u2.jdbc-<version>.jar already built
```

Normally run via the root `build.ps1`.

## Integration test

```powershell
.\lucee-extension\test\Test-Extension.ps1                 # or: .\build.ps1 -Test
.\lucee-extension\test\Test-Extension.ps1 -KeepRunning    # leave Lucee up to poke at the admin
```

The test unpacks a fresh Lucee Express (default 7.1.2.195; keep `-LuceeVersion` in line with
production) into `build\lucee-test`, drops the `.lex` into `lucee-server\deploy` like a real install,
and requests `test.cfm`, which checks:

1. Exactly one "Universe" extension, at the expected version.
2. `com.rs.u2.jdbc.UniJDBCDriver` loads from OSGi bundle `com.rs.u2.jdbc` at the expected version.
3. The driver accepts `jdbc:rs-u2` URLs.
4. Patched-only members are present (`UniJDBCDateFormatter`, `pinIsolation`), so this is not the stock jar.
5. The admin datasource form `U2.cfc` is deployed.
6. A `queryExecute` through an Application.cfc datasource pinned to `bundleName`/`bundleVersion`
   reaches the driver. It points at 127.0.0.1:31499, so the expected result is the driver's own
   "Middleware connect fail". A class or bundle resolution error fails the test.

It never connects to UniVerse. Admin password is not set; the instance is wiped every run and only
listens while the test runs (the Tomcat shutdown port is disabled).
