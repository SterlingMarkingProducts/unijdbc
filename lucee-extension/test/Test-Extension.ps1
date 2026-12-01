<#
.SYNOPSIS
  Installs a built .lex into a throwaway Lucee Express instance and runs the CFML checks.

.DESCRIPTION
  1. Downloads Lucee Express (cached under build\lucee-cache, SHA-1 verified against Lucee's maven).
  2. Unpacks a fresh instance in build\lucee-test (wiped every run, so the test is repeatable).
  3. Drops the .lex into lucee-server\deploy, exactly like a production drop-in install.
  4. Starts Lucee, requests /hawser/test.cfm, fails on any FAIL line, then kills the instance.

  Never connects to UniVerse: the test datasource points at 127.0.0.1 on an unused port.
  Needs a Java 21+ JDK for Lucee 7 (the driver itself still targets Java 8).

.PARAMETER Version
  Extension version to test. Defaults to the VERSION file.

.PARAMETER LuceeVersion
  Lucee Express version. Keep this in line with the production servers.

.PARAMETER JdkHome
  Java 21+ home for Lucee. Defaults to $env:HAWSER_LUCEE_JDK_HOME, then the newest
  jdk-2x under Program Files (Eclipse Adoptium, Java, Microsoft).

.PARAMETER Port
  HTTP port for the test instance (default 8888; Tomcat's shutdown port is disabled).

.PARAMETER KeepRunning
  Leave Lucee running afterwards (admin: http://127.0.0.1:<port>/lucee/admin/server.cfm).
#>
[CmdletBinding()]
param(
  [string]$Version,
  [string]$LuceeVersion = '7.1.2.195',
  [string]$JdkHome,
  [int]$Port = 8888,
  [switch]$KeepRunning
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Import-Module (Join-Path $PSScriptRoot '..\..\tools\BuildCommon.psm1') -Force

$root = Get-ProjectRoot
if (-not $Version) { $Version = Get-ProjectVersion }
Assert-Version $Version
if (-not $env:HAWSER_BUILD_LOG) { $env:HAWSER_BUILD_LOG = Join-Path $root 'build\lucee-test.log' }

$lex = Join-Path $root "dist\$Version\universe-$Version.lex"
if (-not (Test-Path $lex)) { throw "Not built yet: $lex" }

Write-BuildLog "Lucee integration test: universe-$Version.lex on Lucee $LuceeVersion" -Level STEP

# --- JDK for Lucee (21+) ---
if (-not $JdkHome) { $JdkHome = $env:HAWSER_LUCEE_JDK_HOME }
if (-not $JdkHome) {
  $JdkHome = Get-ChildItem 'C:\Program Files\Eclipse Adoptium', 'C:\Program Files\Java', 'C:\Program Files\Microsoft' -Directory -Filter 'jdk-2*' -ErrorAction SilentlyContinue |
    Where-Object { $_.Name -match '^jdk-(\d+)' } |
    Sort-Object @{ Expression = { [int]($_.Name -replace '^jdk-(\d+).*$', '$1') } }, Name -Descending |
    Select-Object -First 1 -ExpandProperty FullName
}
if (-not $JdkHome) { throw 'No Java 21+ JDK found for Lucee. Pass -JdkHome or set HAWSER_LUCEE_JDK_HOME.' }
$jdk = Resolve-Jdk -JdkHome $JdkHome
if ($jdk.Major -lt 21) { throw "Lucee 7 needs Java 21+, got $($jdk.Version) at $($jdk.Home)" }
Write-BuildLog "Lucee JDK: $($jdk.Home) ($($jdk.Version))"

# --- Lucee Express (cached, verified) ---
$cache = Join-Path $root 'build\lucee-cache'
if (-not (Test-Path $cache)) { New-Item -ItemType Directory -Force $cache | Out-Null }
$zip = Join-Path $cache "lucee-$LuceeVersion-express.zip"
$url = "https://maven.lucee-services.com/org/lucee/lucee/$LuceeVersion/lucee-$LuceeVersion-express.zip"
$ProgressPreference = 'SilentlyContinue'
# SHA-1 because that is the only checksum Lucee's maven publishes. It guards against a corrupt or
# truncated download; HTTPS is what guards against tampering.
$wantSha1 = ((Invoke-WebRequest "$url.sha1" -UseBasicParsing).Content | Out-String).Trim().Split(' ')[0].ToUpper()
if (-not (Test-Path $zip) -or (Get-FileHash $zip -Algorithm SHA1).Hash -ne $wantSha1) {
  Write-BuildLog "Downloading $url"
  Invoke-WebRequest $url -OutFile $zip -UseBasicParsing
}
$gotSha1 = (Get-FileHash $zip -Algorithm SHA1).Hash
if ($gotSha1 -ne $wantSha1) { throw "Lucee Express SHA-1 mismatch: got $gotSha1, expected $wantSha1" }
Write-BuildLog "Lucee Express $LuceeVersion SHA-1 OK"

# --- Fresh instance ---
$inst = Join-Path $root 'build\lucee-test'
Reset-Directory $inst
[IO.Compression.ZipFile]::ExtractToDirectory($zip, $inst)
$serverXml = Join-Path $inst 'conf\server.xml'
$xml = Get-Content $serverXml -Raw
$xml = $xml.Replace('Connector port="8888"', "Connector port=`"$Port`"").Replace('<Server port="8005"', '<Server port="-1"')
[IO.File]::WriteAllText($serverXml, $xml)

$deploy = Join-Path $inst 'lucee-server\deploy'
New-Item -ItemType Directory -Force $deploy | Out-Null
Copy-Item $lex $deploy

$web = Join-Path $inst 'webapps\ROOT\hawser'
New-Item -ItemType Directory -Force $web | Out-Null
foreach ($f in Get-ChildItem (Join-Path $PSScriptRoot 'cfml') -File) {
  Expand-Template -TemplatePath $f.FullName -OutputPath (Join-Path $web $f.Name) -Tokens @{ VERSION = $Version }
}

# --- Run ---
$env:JAVA_HOME = $jdk.Home
$env:JRE_HOME = $jdk.Home
$env:CATALINA_HOME = $inst
$env:CATALINA_BASE = $inst
$proc = Start-Process -FilePath (Join-Path $inst 'bin\catalina.bat') -ArgumentList 'run' -WorkingDirectory $inst `
  -RedirectStandardOutput (Join-Path $inst 'logs\stdout.txt') -RedirectStandardError (Join-Path $inst 'logs\stderr.txt') `
  -WindowStyle Hidden -PassThru
Write-BuildLog "Started Lucee (pid $($proc.Id)) on port $Port"

$failed = $true
try {
  $testUrl = "http://127.0.0.1:$Port/hawser/test.cfm"
  $deadline = (Get-Date).AddMinutes(5)
  $body = $null
  while ((Get-Date) -lt $deadline) {
    if ($proc.HasExited) { throw "Lucee exited early (code $($proc.ExitCode)); see $inst\logs" }
    try {
      $resp = Invoke-WebRequest $testUrl -UseBasicParsing -TimeoutSec 120
      $body = $resp.Content.Trim()
      # The deploy folder is polled; wait until the extension has actually been installed
      if ($body -notmatch 'FAIL exactly one Universe extension installed :: found 0') { break }
    } catch {
      Write-Verbose "Lucee not answering yet: $($_.Exception.Message)"
    }
    Start-Sleep -Seconds 5
  }
  if (-not $body) { throw "No response from $testUrl within 5 minutes; see $inst\logs" }

  $lines = @($body -split "`r?`n" | Where-Object { $_ -match '^(PASS|FAIL) ' })
  foreach ($l in $lines) { Write-BuildLog "  $l" -Level $(if ($l -like 'FAIL*') { 'ERROR' } else { 'INFO' }) }
  $fails = @($lines | Where-Object { $_ -like 'FAIL*' })
  if ($lines.Count -eq 0) { throw "Unexpected test output:`n$body" }
  if ($fails.Count) { throw "$($fails.Count) Lucee check(s) failed" }
  $failed = $false
  Write-BuildLog "Lucee integration test PASSED ($($lines.Count) checks)" -Level STEP
} finally {
  if ($KeepRunning -and -not $failed) {
    Write-BuildLog "Left running: http://127.0.0.1:$Port/lucee/admin/server.cfm (stop: taskkill /T /F /PID $($proc.Id))"
  } else {
    # taskkill may warn on stderr (child already gone); must not throw from finally on PowerShell 5.1
    $ErrorActionPreference = 'Continue'
    & taskkill.exe /T /F /PID $proc.Id 2>&1 | Out-Null
    Write-BuildLog 'Lucee stopped'
  }
}
