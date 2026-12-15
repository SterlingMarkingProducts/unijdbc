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
| `test/offline/OfflineChecks.java` | Offline regression checks run by every build: the patched classes driven through stand-in connection and protocol objects, no server. |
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

When the project was consolidated (1.0.3), all 14 patched classes produced bytecode identical to the last
hand-built jar (`C:\u2jdbc\com.rs.u2.jdbc-1.0.1.jar`, 2026-07-14). This was confirmed with `javap -c -p`.
Changes since then are listed in `CHANGELOG.md`.

| Class | Change |
|---|---|
| `UniJDBCStatementImpl` | **Result-drain fix**: `getUpdateCount()` returns -1 once the result is a ResultSet, so CF/Lucee's drain loop ends instead of hanging after UPDATE/INSERT/DELETE. Cursor for DML closed immediately (no lingering server-side lock); if that close fails the write is still reported as done and `close()` retries it. `close()` is idempotent. |
| `UniJDBCConnectionImpl` | Rollback of the pending transaction on close and on `abort()`, without opening a new one before the disconnect. JDBC 4 `close()`/`isValid()`/`abort()` semantics; `isValid()` reads one VOC record by key. `finalize()` no longer silently swallows close failures. Mutex wait method reconstructed from bytecode (JD-Core could not decompile it). Exposes the Cfg and DeciConfig for the ports below. |
| `UniJDBCResultSetImpl` | `close()` on a closed ResultSet is a no-op (JDBC 4). |
| `UniJDBCDatabaseMetaData` | `getDefaultTransactionIsolation()` reported READ_COMMITTED (a lie: UV sessions start at 0). CF10 reset every pooled connection to it, so UV took read locks during SELECT scans and aborted with 1502 on any locked record. |
| `UniJDBCConnectionCfg`, `UniJDBCProtocolU2Impl` | **`pinisolation` URL property** (0, 1, 2, 4 or 8): pins the session isolation and ignores `setTransactionIsolation()` calls. For CF10, whose JRun pool hard-codes READ_COMMITTED. A blank, non-numeric or non-positive `maxfetchbuff`/`maxfetchcols` keeps the driver default instead of throwing `NumberFormatException` (stock behaviour, which failed every connection on that datasource). `getTransactionIsolation()` reports a level set outside a transaction straight away. Plus JD-Core artefact repairs (int/boolean slot confusion on the wire, `byte` loop counters). |
| `UniJDBCDATE`, `UniJDBCTIME`, `UniJDBCDateTime`, `UniJDBCDateFormatter` (new) | Calendar variants of `getDate`/`getTime`/`getTimestamp` and cross-type conversions (the vendor threw "Can not convert to : Date object", which broke Lucee's DateCast). `convertDateFormat` property ported from 5.4.3.1000. |
| `UniJDBCBaseDecimal`, `UniJDBCConnection` | `DeciConfig` locale decimal separator, ported from 5.4.3.1000 (null-safe). |
| `UniRPCSocket` | Hardened against races and double-close under load (ported from 5.4.3.1000). |
| `UniJDBCSqliConnReUsableConnection` | Refresh failures on return-to-pool are reported to the pool listener, so stale or lock-holding connections get evicted. |

## Connection URL

```
jdbc:rs-u2://<host>:<port>/<account>;dbmstype=UNIVERSE;user=..;password=..[;clientencoding=Cp1252][;pinisolation=0][;maxfetchbuff=32000][;maxfetchcols=1000][;tracelevel=5;tracefile=C:/path/trace.log]
```

The account goes after `/`, and options are separated with `;` (not `?` or `&`). Option names are not
case-sensitive, and URL options override the driver's built-in defaults.

`maxfetchbuff` and `maxfetchcols` are the UCI fetch limits: how many bytes, and how many column values,
the server may put in one fetch buffer. They are sent to the server when the connection opens. The
driver defaults are 8192 bytes and 400 values. A result row longer than `maxfetchbuff` fails with
`UniVerse/SQL: Row length exceeds buffer size` (UCI error 930122; *U2 ODBC Developer Guide* p. 18,
*UCI Developer Guide* p. 18). Rocket's JDBC manual does not list these as URL properties, but the stock
driver honours them (`UniJDBCDriver` URL parsing, then `UniJDBCConnectionCfg.applyCfg`), and
`;maxfetchbuff=...;maxfetchcols=...` fixed a 930122 failure on CF10 in December 2026. A dictionary
`DATATYPE` does not help with 930122: it only sets the column's declared precision, and JDBC still
fetches the full value up to the buffer limit (*JDBC Developer Guide* p. 31).

Port 31438 is the default port of the UniRPC daemon (`unirpcd`), which every U2 client service shares.
The driver connects to the **`uvserver`** service for UniVerse (`UniJDBCTokens.UV_UCI_SERVICE`; `udserver`
for UniData), the same UCI server that ODBC uses. `uvcs` and `udcs` are the UniObjects services and are not
used by JDBC. The service must be listed in `unirpcservices` on the server, and its idle timeout there
(default 3600 s) is how long an idle pooled connection survives before the server drops it.

## Isolation levels on UniVerse

What each level means on the server, so `pinisolation` and `<cftransaction isolation="...">` are chosen
knowingly. Page numbers are from Rocket's UniVerse 11.3.5 manuals; our server runs 11.3.1.

**Sessions start at level 0.** The BASIC User Guide says "the UniVerse default isolation level 0 is used"
(p. 51), the User Reference shows a session's `SET.SQL` settings as `ISOLATION "0"` (p. 295), and this driver
initialises UniVerse sessions at 0. *SQL Administration for DBAs* says the default is 1 (p. 91); that is the
odd one out.

The driver maps the JDBC constants to UniVerse levels in `UniJDBCProtocolU2Impl.setIsoLevel()`. What each
level locks comes from *SQL Administration for DBAs* p. 91:

| `pinisolation` / JDBC constant | UV level | SELECT takes | DELETE, INSERT, UPDATE take |
|---|---|---|---|
| `0` `TRANSACTION_NONE` | 0 NO.ISOLATION | no locks | update record lock (RU) |
| `1` `TRANSACTION_READ_UNCOMMITTED` | 1 READ.UNCOMMITTED | no locks | RU |
| `2` `TRANSACTION_READ_COMMITTED` | 2 READ.COMMITTED | shared record lock (RL) | RU |
| `4` `TRANSACTION_REPEATABLE_READ` | 3 REPEATABLE.READ | RL | RU |
| `8` `TRANSACTION_SERIALIZABLE` | 4 SERIALIZABLE | shared file lock (FS) | RU and intent file lock (IX) |

If one statement would need more than `MAXRLOCK` record locks, UniVerse takes a file lock instead (p. 91).

What that means in practice:

- **The cost of 0 (and 1): dirty reads.** SELECT takes no locks, so it can return changes another session has
  written but not yet committed: a BASIC program inside `BEGIN TRANSACTION`, or another JDBC connection with
  autocommit off. If that transaction rolls back, the page showed data that never existed. We accept this
  deliberately. It is what lets portal scans run past records the ERP has locked.
- **Writes wait at every level.** UPDATE, INSERT and DELETE always need RU locks. A write that meets a record
  another session has locked (for example a UniObjects desktop app's `READU`) waits for the SQL `LOCK.WAIT`
  time, **3600 s by default** (User Reference p. 294). The User Reference lets clients `CALL` `SET.SQL` to change
  `LOCK.WAIT` (p. 295, stated for ODBC; untested over JDBC). `pinisolation` does not help here.
- **2 and above break directory files.** SELECT on type 1, 19 or 25 files is allowed only at level 0 or 1
  (*SQL Reference* p. 98).
- **No changes inside a transaction.** UniVerse refuses an isolation change inside a transaction:
  `950604 Fatal error: ISOLATION level cannot be changed during a transaction` (*BASIC SQL Client Interface
  Guide* p. 49). The stock driver says it defers the change until commit or rollback (*JDBC Developer Guide*
  p. 41); `pinisolation` ignores the request altogether.
- **Lucee needs `pinisolation=0` too.** When a `<cftransaction>` ends, Lucee resets the connection to the
  datasource's default isolation (`DatasourceManagerImpl.end()`). It learns that default from the first
  connection's `getTransactionIsolation()`, and treats the 0 this driver reports as "unknown, use
  READ_COMMITTED" (`DataSourceSupport.getValidTransactionIsolation()`, Lucee 7.0 source). So every pooled
  connection that has been through a `<cftransaction>` runs at level 2 from then on, and full-table scans on
  it abort with 1502. Seen with `test-driver.cfm` step 6 on Lucee 7, 2026-12-15. Without the pin the failure
  looks random, because it depends on which pooled connection a query gets.
- **Error 1502 is not in Rocket's manuals.** "Unable to continue. Aborting!" on a SELECT scan at level 2 that
  meets a locked record is our own finding, from `docs/traces/cf10.txt` (July 2026).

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
