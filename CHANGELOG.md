# Changelog

Versions are lock-step: extension version = driver `Bundle-Version` = jdbc descriptor `bundleVersion`.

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
