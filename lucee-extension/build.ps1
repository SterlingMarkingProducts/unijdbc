<#
.SYNOPSIS
  Packages the Lucee extension (universe-<version>.lex) around a built driver jar.

.DESCRIPTION
  A .lex is a zip:
    META-INF/MANIFEST.MF              extension descriptor (from src\META-INF\MANIFEST.template.mf)
    META-INF/logo.png                 admin icon
    context/admin/dbdriver/U2.cfc     Lucee admin datasource form (adds Client Encoding, Max Fetch Buffer, Max Fetch Columns)
    jars/com.rs.u2.jdbc-<v>.jar       the OSGi driver bundle

  The extension id 269E0BEE-614F-40D4-8F2940613E5FFF01 is permanent: it is what makes an upload
  update the installed "Universe" extension instead of installing a second one. Never change it.

  Extension version, jdbc descriptor bundleVersion and the jar's Bundle-Version move in lock-step;
  this script refuses to package a jar whose Bundle-Version differs from -Version.

  Idempotent: staging under build\lucee-extension is rebuilt every run. Refuses to overwrite an
  existing .lex for the same version unless -Force.

.PARAMETER Version
  Extension version (x.y.z). Defaults to the VERSION file in the project root.

.PARAMETER DriverJar
  Driver jar to embed. Defaults to dist\<version>\com.rs.u2.jdbc-<version>.jar.

.PARAMETER OutDir
  Output folder. Defaults to dist\<version>.

.PARAMETER JdkHome
  JDK (for the jar tool). Same resolution as driver\build.ps1.

.PARAMETER Force
  Overwrite an existing .lex for this version.
#>
[CmdletBinding(SupportsShouldProcess)]
param(
  [string]$Version,
  [string]$DriverJar,
  [string]$OutDir,
  [string]$JdkHome,
  [switch]$Force
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Import-Module (Join-Path $PSScriptRoot '..\tools\BuildCommon.psm1') -Force

$ExtensionId = '269E0BEE-614F-40D4-8F2940613E5FFF01'

$root = Get-ProjectRoot
if (-not $Version) { $Version = Get-ProjectVersion }
Assert-Version $Version
if (-not $OutDir) { $OutDir = Join-Path $root "dist\$Version" }
if (-not $DriverJar) { $DriverJar = Join-Path $root "dist\$Version\com.rs.u2.jdbc-$Version.jar" }
if (-not $env:HAWSER_BUILD_LOG) { $env:HAWSER_BUILD_LOG = Join-Path $root 'build\lucee-extension-build.log' }

$work = Join-Path $root 'build\lucee-extension'
$stage = Join-Path $work 'stage'
$src = Join-Path $PSScriptRoot 'src'
$lexName = "universe-$Version.lex"
$outLex = Join-Path $OutDir $lexName

Write-BuildLog "Lucee extension build $Version -> $outLex" -Level STEP

if (-not (Test-Path $DriverJar)) { throw "Driver jar not found: $DriverJar (run driver\build.ps1 first)" }
if ((Test-Path $outLex) -and -not $Force) {
  throw "$outLex already exists. Bump VERSION for a new release, or pass -Force to rebuild this version."
}
if (-not $PSCmdlet.ShouldProcess($outLex, 'Build Lucee extension')) { return }

# Lock-step check: the embedded bundle must carry the same version as the extension
$jarManifest = ConvertFrom-ManifestText (Read-ZipEntryText $DriverJar 'META-INF/MANIFEST.MF')
if ($jarManifest['Bundle-SymbolicName'] -ne 'com.rs.u2.jdbc') { throw "Driver jar Bundle-SymbolicName is '$($jarManifest['Bundle-SymbolicName'])'" }
if ($jarManifest['Bundle-Version'] -ne $Version) {
  throw "Driver jar Bundle-Version is '$($jarManifest['Bundle-Version'])' but extension version is '$Version'. Rebuild the driver with the same version."
}
Write-BuildLog "Driver jar: $DriverJar (Bundle-Version $($jarManifest['Bundle-Version']))"

$jdk = Resolve-Jdk -JdkHome $JdkHome

Reset-Directory $work
New-Item -ItemType Directory -Force (Join-Path $stage 'META-INF'), (Join-Path $stage 'jars') | Out-Null
if (-not (Test-Path $OutDir)) { New-Item -ItemType Directory -Force $OutDir | Out-Null }

# Stage content
Copy-Item (Join-Path $src 'META-INF\logo.png') (Join-Path $stage 'META-INF\logo.png')
Copy-Item (Join-Path $src 'context') $stage -Recurse
$jarEntry = "com.rs.u2.jdbc-$Version.jar"
Copy-Item $DriverJar (Join-Path $stage "jars\$jarEntry")

$manifest = Join-Path $work 'MANIFEST.MF'
Expand-Template -TemplatePath (Join-Path $src 'META-INF\MANIFEST.template.mf') -OutputPath $manifest -Tokens @{
  VERSION    = $Version
  BUILD_DATE = (Get-Date -Format 'yyyy-MM-dd HH:mm:ss')
  GIT        = Get-GitDescription
}

# Package into build\, verify, then publish
$workLex = Join-Path $work $lexName
Invoke-Native $jdk.Jar @('cfm', $workLex, $manifest, '-C', $stage, '.')

Write-BuildLog 'Verifying extension' -Level STEP
$entries = @(Get-ZipEntryName $workLex)
$required = @('META-INF/MANIFEST.MF', 'META-INF/logo.png', 'context/admin/dbdriver/U2.cfc', "jars/$jarEntry")
$missing = @($required | Where-Object { $entries -notcontains $_ })
if ($missing.Count) { throw "Extension is missing: $($missing -join ', ')" }
$jars = @($entries | Where-Object { $_ -like 'jars/*.jar' })
if ($jars.Count -ne 1) { throw "Expected exactly one jar in jars/, found: $($jars -join ', ')" }

$m = ConvertFrom-ManifestText (Read-ZipEntryText $workLex 'META-INF/MANIFEST.MF')
if ($m['id'] -ne "`"$ExtensionId`"") { throw "Extension id is $($m['id']), expected $ExtensionId" }
if ($m['version'] -ne "`"$Version`"") { throw "Extension version is $($m['version']), expected $Version" }
if ($m['jdbc'] -notmatch "'bundleVersion':'$([regex]::Escape($Version))'") { throw "jdbc descriptor bundleVersion does not match $Version" }
if ($m['jdbc'] -notmatch "'bundleName':'com\.rs\.u2\.jdbc'") { throw 'jdbc descriptor bundleName is not com.rs.u2.jdbc' }

# The admin form (U2.cfc this.dsn) and the jdbc descriptor must build the same connection string,
# or datasources behave differently depending on how they were created.
$cfcText = Read-ZipEntryText $workLex 'context/admin/dbdriver/U2.cfc'
if ($cfcText -notmatch 'this\.dsn\s*=\s*"([^"]+)"') { throw 'Cannot find this.dsn in U2.cfc' }
$cfcDsn = $Matches[1]
if ($m['jdbc'] -notmatch "'connectionString':'([^']+)'") { throw 'Cannot find connectionString in the jdbc descriptor' }
$descDsn = $Matches[1]
if ($cfcDsn -ne $descDsn) { throw "Connection string mismatch:`n  U2.cfc     $cfcDsn`n  descriptor $descDsn" }
Write-BuildLog "Connection string (U2.cfc = descriptor): $descDsn"

$innerHash = $null
$zip = [IO.Compression.ZipFile]::OpenRead($workLex)
try {
  $s = $zip.GetEntry("jars/$jarEntry").Open()
  try { $innerHash = ([BitConverter]::ToString([Security.Cryptography.SHA256]::Create().ComputeHash($s))).Replace('-', '') } finally { $s.Dispose() }
} finally { $zip.Dispose() }
if ($innerHash -ne (Get-FileHash $DriverJar -Algorithm SHA256).Hash) { throw 'Embedded jar differs from the driver jar' }

foreach ($e in $entries) { Write-BuildLog "  $e" }
Write-BuildLog "id $ExtensionId, version $Version, bundleVersion $Version, embedded jar SHA-256 matches"

Copy-Item $workLex $outLex -Force
$sha = (Get-FileHash $outLex -Algorithm SHA256).Hash
Write-BuildLog "Extension OK: $outLex ($((Get-Item $outLex).Length) bytes, SHA-256 $sha)" -Level STEP
Get-Item $outLex
