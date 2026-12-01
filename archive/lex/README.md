# Archived extensions (pre-repo)

Hand-built and deployed before this repo existed. Kept for rollback only. This pipeline does not
reproduce them.

| File | Extension version | Bundle inside | Notes |
|---|---|---|---|
| `universe-1.0.1.lex` | 1.0.1 | `com.rs.u2.jdbc` 1.0.1 (jar built 2026-07-03 18:58) | first patched release |
| `universe-1.0.2.lex` | 1.0.2 | same 1.0.1 jar | adds the Client Encoding field to `U2.cfc`. Its descriptor still says `bundleVersion: 1.0.1` |

Neither contains the `pinisolation` / `getDefaultTransactionIsolation` fixes (first released in 1.0.3).
