# unijdbc (HAWSER)

**HAWSER**: the patched Rocket UniJDBC driver for UniVerse, and the Lucee extension that ships it.

A hawser is the heavy line that ties a ship to the dock. This project is the line between our
Lucee (and ColdFusion 10) servers and the UniVerse ERP on smpaixprd.

## Why this exists

The stock Rocket driver (2.161.2) was unusable from ColdFusion and Lucee for years:

- **"UPDATE succeeds but the request hangs forever."** `getUpdateCount()` never returned -1 after a
  write, so the engine's result-drain loop never ended. Restarting the service to clear it orphaned
  the U2 session mid-transaction, leaving "phantom" record locks until reboot.
- **Orphaned transactions.** `Connection.close()` never committed or rolled back.
- **CF10 scans aborting (UV error 1502).** Driver metadata claimed READ_COMMITTED as the default
  isolation, so CF ran every query at that level and UV aborted any scan that hit a locked record.
  CF10's JRun pool also forces READ_COMMITTED itself, hence the `pinisolation` URL property.
- **Lucee "Can not convert to : Date object".** The vendor never implemented the Calendar variants
  of the date getters.
- Plus decompiler artefacts that only bite when recompiled (int counters typed as `byte`, which
  overflow at 128 bytes in `serverFetch`).

Per-class detail: [driver/README.md](driver/README.md#patches-in-this-build). History before this repo
is on the `claude/analyze-unijdbc-driver-WYbs2` branch (July 2026 commits, one fix per commit).

## What is in here

| Path | What it is |
|---|---|
| `VERSION` | The one version number. Extension version, OSGi `Bundle-Version` and the `bundleVersion` in the extension's jdbc descriptor all come from it. |
| `build.ps1` | The pipeline: driver jar, then Lucee extension, then (with `-Test`) a real-Lucee install test. |
| `driver/` | The driver: stock Rocket jar + patched sources + OSGi manifest + offline verifier. See [driver/README.md](driver/README.md). |
| `lucee-extension/` | The `.lex` packaging: descriptor, admin datasource form (`U2.cfc`), logo, Lucee integration test. See [lucee-extension/README.md](lucee-extension/README.md). |
| `tools/BuildCommon.psm1` | Shared build helpers (logging, JDK discovery, manifest templating). |
| `archive/lex/` | The 1.0.1 and 1.0.2 extensions that were deployed before this repo existed (rollback only). |
| `CHANGELOG.md` | What changed in each release. |
| `build/`, `dist/` | Build output (git-ignored). |

## Requirements

- Windows PowerShell 5.1 or PowerShell 7+.
- A JDK 8+ for the driver build. JDK 8 is preferred (CF10 runs Java 8); with 9+ the build uses `--release 8`.
  Picked up from `-JdkHome`, `HAWSER_JDK_HOME`, `JAVA_HOME`, or `javac` on PATH.
- For `-Test` only: a Java 21+ JDK (Lucee 7) and internet access the first time (Lucee Express is
  downloaded once into `build\lucee-cache` and SHA-1 checked).

## Making a change and shipping it

1. Edit the driver. Patched classes live in `driver/src`. To patch a class that is not patched yet,
   copy it from `driver/reference` (the clean decompile of the stock jar) into the same package path
   under `driver/src`, then edit it. See [driver/README.md](driver/README.md#patching-a-class).
2. Bump `VERSION` (for example `1.0.3` to `1.0.4`). A released version is never overwritten without `-Force`.
3. Add a `CHANGELOG.md` entry.
4. Build and test:

   ```powershell
   .\build.ps1 -Test
   ```

   Output in `dist\<version>\`: `com.rs.u2.jdbc-<version>.jar`, `universe-<version>.lex`,
   `SHA256SUMS.txt`, `build.log`.
5. Commit, tag `v<version>`.
6. Deploy the `.lex` (below).

`.\build.ps1 -Force` rebuilds the current version in place for local iteration. `-WhatIf` shows what would run.

## Deploying to Lucee

The extension id `269E0BEE-614F-40D4-8F2940613E5FFF01` matches the one already installed, so
installing a new `.lex` **updates** the existing "Universe" extension in place (tested: 1.0.2 to 1.0.3 and back).

Either:

- **Server Admin**: Extension > Applications > upload `universe-<version>.lex`, or
- **Drop-in**: copy the `.lex` into `<lucee-server>\deploy\`. Lucee picks it up within about a minute.

Then update any datasource that pins the bundle version (Application.cfc `this.datasources`, or the
admin datasource definition) to the new `bundleVersion`. The rule is lock-step: one number everywhere.

```cfml
this.datasources["smp"] = {
  class: "com.rs.u2.jdbc.UniJDBCDriver",
  bundleName: "com.rs.u2.jdbc",
  bundleVersion: "1.0.3",
  connectionString: "jdbc:rs-u2://smpaixprd:31438/SMP;dbmstype=UNIVERSE;clientencoding=Cp1252;pinisolation=0",
  username: "...",
  password: "..."
};
```

Rollback: install the previous `.lex` (from `dist\` or `archive\lex\`) and set `bundleVersion` back.

## Deploying to ColdFusion 10

CF10 does not use OSGi. Copy `com.rs.u2.jdbc-<version>.jar` over the driver jar on the CF classpath
(keep the original filename CF expects) and restart the ColdFusion service. For CF10 you probably also
want `pinisolation=0` in the JDBC URL; see [Isolation levels on UniVerse](driver/README.md#isolation-levels-on-universe) for what each level locks and what level 0 costs.

## Testing against UniVerse

The pipeline never connects to UniVerse. The live JDBC tests in `driver/test/live` do, and most of them
**write** (CREATE TABLE, INSERT, UPDATE). They are a manual harness for a dedicated test account only.
Read [driver/test/live/README.md](driver/test/live/README.md) first.
