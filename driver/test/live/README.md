# UniJDBC driver live test harness

> **These tests write to UniVerse.** `CreateTestTable` runs CREATE TABLE and INSERT.
> `TestDrainLoop`, `TestRealUpdate`, `TestPreparedLikeCF`, `TestLaterFixes` and `test-driver.cfm` run UPDATEs. `TestUniJDBC` runs a no-op UPDATE.
> Never point them at a production account (SMP, SMP.ACC). Use a dedicated test account and
> table, set up and approved by the ERP admin (Mark Manning). They are deliberately **not** part of
> the build pipeline. The pipeline's checks are offline (`driver/tools/VerifyJar.java`) and against
> a throwaway Lucee (`lucee-extension/test`).

Standalone tests for the patched Rocket UniJDBC driver (`driver/src`).
All were validated (July 2026) against UniVerse 11.3 from a Windows box running the same
Java 8 as the ColdFusion 10 / Lucee servers.

## The short way: run-tests.cmd

`run-tests.cmd` compiles every test against `dist\<VERSION>\com.rs.u2.jdbc-<VERSION>.jar`, asks for the
password (never saved) and runs the tests in order, ending with one pass/fail line.

```cmd
driver\test\live\run-tests.cmd          all tests
driver\test\live\run-tests.cmd setup    create the JDBCTEST table first
driver\test\live\run-tests.cmd quick    TestDrainLoop and TestLaterFixes only
```

Server, account, table and jar are set at the top of the file, or with `set U2_HOST=...` (also
`U2_PORT`, `U2_ACCOUNT`, `U2_USER`, `U2_FILE`, `U2_ID`, `U2_JAR`, `U2_DATEFILE`, `U2_DATECOL`) before
running it. The rest of this page is the same thing by hand.

## Compile

From this folder, against a built jar (adjust the version):

```cmd
set JAR=..\..\..\dist\1.0.3\com.rs.u2.jdbc-1.0.3.jar
javac -source 1.8 -target 1.8 -encoding UTF-8 -d ..\..\..\build\live-tests -classpath %JAR% *.java
```

In the examples below, replace `uni-jdbc-PATCHED.jar` with `%JAR%`, and `.` with `..\..\..\build\live-tests`.

## Common arguments

```
<host> <port> <account> <user> <password> [file] [id]
e.g.:  192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
```

Port 31438 is the default UniRPC daemon port, shared by every U2 service (this driver uses the
`uvserver` service; see the driver README). `file`/`id` name a UV table + record you
can safely modify; create one with `CreateTestTable` first.

URL format the driver expects (used by all tests):
`jdbc:rs-u2://host:port/account;dbmstype=UNIVERSE;opt=val;...`
(account after `/` not `:`, options separated with `;` not `?`/`&`).

## The tests, in the order you'd run them

| Test | What it proves | Run time |
|---|---|---|
| `CreateTestTable` | Makes the throwaway `JDBCTEST` table (ID, TEXT) with 3 rows | once, as setup |
| `TestDrainLoop` | **The critical regression test.** Runs CF/Lucee's exact result-drain loop after an UPDATE. Stock driver: loop never terminates (`getUpdateCount()` never returns -1) = the "UPDATE succeeds but request hangs forever" bug. Patched: terminates in 2 iterations. | seconds |
| `TestUniJDBC` | Connectivity, JDBC 4 close/isValid idempotency, rollback-on-close (no-op UPDATE) | seconds |
| `TestRealUpdate` | Real data-mutating UPDATEs, autoCommit true and false, rollback-on-close verified by read-back | seconds |
| `TestPreparedLikeCF` | PreparedStatement.execute() path exactly as CF calls it, incl. connection reuse and `?` parameter binding | seconds |
| `TestLaterFixes` | `isValid()`, rows wider than 127 bytes, isolation get/set and `pinisolation=0`. Two extra arguments (`dateFile dateColumn`) add a DATE column read through `getDate(int, Calendar)` and `getTimestamp`. Added in 1.0.5; passed against UniVerse 11.3 on 2026-12-15, DATE check included. | seconds |

Example:

```cmd
java -cp ".;uni-jdbc-PATCHED.jar" CreateTestTable   192.168.11.50 31438 WWWSMP root secret
java -cp ".;uni-jdbc-PATCHED.jar" TestDrainLoop     192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
java -cp ".;uni-jdbc-PATCHED.jar" TestUniJDBC       192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
java -cp ".;uni-jdbc-PATCHED.jar" TestRealUpdate    192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
java -cp ".;uni-jdbc-PATCHED.jar" TestPreparedLikeCF 192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
java -cp ".;uni-jdbc-PATCHED.jar" TestLaterFixes   192.168.11.50 31438 WWWSMP root secret JDBCTEST 002
```

(`.;jar` classpath is Windows syntax; on Linux/Mac use `.:jar`.)

## In-engine check: test-driver.cfm

`TestDrainLoop` proves the jar; `test-driver.cfm` proves the engine is actually loading it, through
`<cfquery>`/`<cftransaction>` (the code path that hung). Drop it into a web root on the CF10 or Lucee
server and browse to `test-driver.cfm?dsn=<datasource>&tbl=JDBCTEST&id=002`. Add `&datecol=TEST_DATE` (a DATE
column in that table) to include the DATE check. Steps 6 to 8 (wide rows and a full-table scan, DATE
column, pool reuse) were added in 1.0.6. Output is flushed before
each step, so if the page freezes, the last `RUNNING` line is the step that hung. Step 2 deliberately
uses an unparameterized UPDATE to exercise the plain `Statement` path; the table name is whitelisted
and every other value is bound with `cfqueryparam`. Remove the page from the server afterwards.

## Gate for deployment

`TestDrainLoop` printing

```
  iter 1: updateCount = 1
  iter 2: updateCount = -1
PASS: drain loop terminated in 2 iterations.
```

is the one result that matters before dropping the jar into CF/Lucee. If it
hits the 25-iteration guard instead, the stock `UniJDBCStatementImpl.class` is
still in the jar.

Several tests write driver trace logs (`unijdbc-trace*.log`, `trace-ps.log`)
into the working directory. The line

```
UniJDBCConnectionImpl#close():rolling back pending transaction before disconnect
```

confirms the rollback-on-close fix executed.
