# Changelog

Versions are lock-step: extension version = driver `Bundle-Version` = jdbc descriptor `bundleVersion`.

## Unreleased

- Test: `CreateTestTable` adds `TEST_DATE` (DATE) and `TEST_TIME` (TIME) columns with edge-case values
  (31 Dec 1967 = day 0, 1 Jul 1965 = day -913, 00:00:00 and 23:59:59), so `TestLaterFixes`' date
  check has data: `U2_DATEFILE=JDBCTEST`, `U2_DATECOL=TEST_DATE`. On smpaixprd `JDBCTEST` is a
  Q-pointer to the plain file `JDBC.TEST`, not an SQL table, so there the two columns are added as
  dictionary records instead (recipe in `driver/test/live/README.md`). Test-only: the driver and
  extension are unchanged.
- Verified: 2026-12-15, the user ran the live tests against smpaixprd (`WWWSMP`) and they passed,
  including `TestLaterFixes`' date check on `JDBCTEST` `TEST_DATE`. That is the first live run of the
  1.0.5 Calendar date conversions. `JDBC.TEST` now carries `TEST_DATE` (attribute 4, `D`, `11R`, SQL
  type `DATE`) and `TEST_TIME` (attribute 5, `MTS`, `8R`, `TIME`) in its dictionary.

## 1.0.5 (2026-12-14)

Deploy note: datasources that pin the bundle need `bundleVersion: "1.0.5"`.

Fixes from the December 2026 code audit. All five live tests (`driver/test/live/run-tests.cmd`) passed
against UniVerse 11.3 on 2026-12-15. `abort()` and the failed-cursor-close path are covered by
`OfflineChecks` only. Not yet run inside Lucee or CF10.

- Driver: a cursor-close failure after a completed UPDATE/INSERT/DELETE no longer makes
  `executeUpdate()`/`execute()` throw. The row was already written, so a caller that retried would
  have written twice. The failure is traced and the close is retried by `Statement.close()`.
- Driver: `Connection.close()` rolls back only when a transaction is actually open. It used to start
  a fresh server transaction straight after the rollback, just before disconnecting.
- Driver: `Connection.abort()` rolls back the pending transaction and drops the statement list before
  disconnecting, and no longer races `close()`.
- Driver: `isValid()` on UniVerse reads one VOC record by key instead of counting the whole VOC file.
- Driver: `getTransactionIsolation()` reports the level given to `setTransactionIsolation()` when no
  transaction is open. It used to keep reporting the previous level until the next statement ran.
- Driver: `DeciConfig` with a value the driver cannot decode gives SQL NULL instead of
  `NullPointerException`.
- Driver: JD-Core artefact repair in `UniJDBCConnectionCfg.loadDefaultProperties()` (`byte` loop counter
  over tables of up to 95 entries; one more entry past 127 would have looped forever).
- Extension: Pin Isolation field in the admin datasource form (`U2.cfc`) and the jdbc descriptor, passed
  as `pinisolation`, default 0. Lucee moves a connection to READ_COMMITTED when a `<cftransaction>` ends,
  and full-table scans on that pooled connection then abort with 1502 (found with `test-driver.cfm` on
  Lucee 7, 2026-12-15; see "Isolation levels on UniVerse" in the driver README). Datasources that already
  exist keep their stored connection string: re-save them in the admin, or add `;pinisolation=0` by hand
  (Application.cfc datasources always need it by hand).
- Test: `test-driver.cfm` gains a wide-row full-table scan, a DATE column check and repeated pool reuse.
- Build: `driver/test/offline/OfflineChecks.java` runs in every driver build, after `VerifyJar`.
  It covers the result-drain contract, the write/close fix, `DeciConfig` and isolation, with no server.
- Test: `driver/test/live/TestLaterFixes.java` covers `isValid()`, rows wider than 127 bytes,
  isolation get/set and `pinisolation`, and optionally a DATE column.

## 1.0.4 (2026-12-01)

Deploy note: datasources that pin the bundle need `bundleVersion: "1.0.4"`.

- Extension: Max Fetch Buffer and Max Fetch Columns fields in the admin datasource form (`U2.cfc`),
  passed as `maxfetchbuff` / `maxfetchcols` in the connection string. Defaults are the driver's own
  (8192 bytes, 400 values). Raise Max Fetch Buffer when a query fails with
  "UniVerse/SQL: Row length exceeds buffer size" (UCI error 930122).
- Driver: a blank, non-numeric or non-positive `maxfetchbuff`/`maxfetchcols` keeps the default instead of
  throwing `NumberFormatException` while parsing the URL, which failed every connection on that
  datasource (stock behaviour, confirmed with an offline probe).
- Docs: port 31438 / `uvserver` service note; "Isolation levels on UniVerse" section; fetch limits in
  the connection URL section.
- Extension: the jdbc descriptor's connection string now carries `maxfetchbuff` / `maxfetchcols` too,
  matching `U2.cfc`. The extension build fails if the two ever differ.
- Test: `test.cfm` checks that the deployed `U2.cfc` carries all three custom fields.

## 1.0.3 (2026-12-01, first build from this repo)

- Driver: `pinisolation` URL property (pin transaction isolation, for CF10's JRun pool).
- Driver: `DatabaseMetaData.getDefaultTransactionIsolation()` no longer claims READ_COMMITTED.
- Driver: OSGi manifest rebuilt. Bogus `Main-Class` and `Provide-Capability` headers dropped,
  provenance headers added.
- Driver: `META-INF/services/java.sql.Driver` restored. The 2022 bundle had it; the July 2026
  rebuilds from the stock Rocket jar lost it.
- Extension: `bundleVersion` in the jdbc descriptor now matches the bundle (1.0.2 said 1.0.1).
- Build: scripted pipeline with offline jar verification and a real-Lucee install test.

These driver changes were first built by hand on 2026-07-14 as a jar still stamped 1.0.1
(`C:\u2jdbc\com.rs.u2.jdbc-1.0.1.jar`). That jar was never packaged into a `.lex`.

## 1.0.2 (2026-07-06, hand-built, `archive/lex/universe-1.0.2.lex`)

- Extension only: Client Encoding field in the admin datasource form, `clientencoding` in the
  connection string template. Same jar as 1.0.1 (bundle 1.0.1).

## 1.0.1 (2026-07-03, hand-built, `archive/lex/universe-1.0.1.lex`)

- First patched build: result-drain fix, rollback on close, JDBC 4 close/isValid semantics,
  Calendar date/time getters, ports from 5.4.3.1000 (DeciConfig, convertDateFormat, UniRPCSocket hardening).

## 1.0.0

- Stock Rocket `uni-jdbc-2.161.2.jar`, auto-wrapped by Lucee (no OSGi headers).
