<#
.SYNOPSIS
  Builds the patched Rocket UniJDBC driver as an OSGi bundle jar (com.rs.u2.jdbc-<version>.jar).

.DESCRIPTION
  The decompiled vendor tree does not recompile as a whole, so this is an overlay build:
    1. Verify the stock vendor jar (pinned SHA-256).
    2. Compile only driver\src (the patched classes) against the stock jar, Java 8 bytecode.
    3. Unpack the stock jar, remove each patched class and its inner classes, drop in the compiled ones.
    4. Stamp the OSGi manifest from driver\osgi\MANIFEST.template.mf.
    5. Package, run the offline verifier (driver\tools\VerifyJar.java) and the offline regression
       checks (driver\test\offline\OfflineChecks.java). No DB connection is made.

  Idempotent: intermediate output under build\driver is rebuilt from scratch every run.
  Refuses to overwrite an existing jar for the same version unless -Force.

.PARAMETER Version
  Bundle version (x.y.z). Defaults to the VERSION file in the project root.

.PARAMETER OutDir
  Output folder. Defaults to dist\<version>.

.PARAMETER JdkHome
  JDK to use. Defaults to $env:HAWSER_JDK_HOME, then $env:JAVA_HOME, then javac on PATH.

.PARAMETER Force
  Overwrite an existing output jar for this version.

.EXAMPLE
  .\driver\build.ps1
.EXAMPLE
  .\driver\build.ps1 -Version 1.0.4 -JdkHome 'C:\Program Files\Eclipse Adoptium\jdk-8.0.514.1-hotspot'
#>
[CmdletBinding(SupportsShouldProcess)]
param(
  [string]$Version,
  [string]$OutDir,
  [string]$JdkHome,
  [switch]$Force
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Import-Module (Join-Path $PSScriptRoot '..\tools\BuildCommon.psm1') -Force

# Stock Rocket jar this build overlays. Identical copies existed in C:\U2\UniDK\jdbc\lib,
# C:\unijdbc-build and C:\u2jdbc\org when the project was consolidated (2026-12-01).
$BaseJarName = 'uni-jdbc-2.161.2.jar'
$BaseJarSha256 = '4362F6F99CF9F592AC0A6A2162433D1028663B5BB3C8DBA78FDDCE4BF2C40F69'

$root = Get-ProjectRoot
if (-not $Version) { $Version = Get-ProjectVersion }
Assert-Version $Version
if (-not $OutDir) { $OutDir = Join-Path $root "dist\$Version" }
if (-not $env:HAWSER_BUILD_LOG) { $env:HAWSER_BUILD_LOG = Join-Path $root 'build\driver-build.log' }

$work = Join-Path $root 'build\driver'
$stage = Join-Path $work 'stage'
$classes = Join-Path $work 'classes'
$toolsOut = Join-Path $work 'tools'
$baseJar = Join-Path $PSScriptRoot "vendor\$BaseJarName"
$srcDir = Join-Path $PSScriptRoot 'src'
$jarName = "com.rs.u2.jdbc-$Version.jar"
$outJar = Join-Path $OutDir $jarName

Write-BuildLog "Driver build $Version -> $outJar" -Level STEP

if ((Test-Path $outJar) -and -not $Force) {
  throw "$outJar already exists. Bump VERSION for a new release, or pass -Force to rebuild this version."
}
if (-not $PSCmdlet.ShouldProcess($outJar, 'Build driver jar')) { return }

# 1. Vendor jar integrity
$hash = (Get-FileHash $baseJar -Algorithm SHA256).Hash
if ($hash -ne $BaseJarSha256) { throw "$BaseJarName SHA-256 is $hash, expected $BaseJarSha256. The base jar has changed." }
Write-BuildLog "Base jar $BaseJarName SHA-256 OK"

$jdk = Resolve-Jdk -JdkHome $JdkHome
Write-BuildLog "JDK: $($jdk.Home) ($($jdk.Version)), target args: $($jdk.TargetArgs -join ' ')"

Reset-Directory $work
New-Item -ItemType Directory -Force $stage, $classes, $toolsOut | Out-Null
if (-not (Test-Path $OutDir)) { New-Item -ItemType Directory -Force $OutDir | Out-Null }

# 2. Compile patched sources against the stock jar
$sources = @(Get-ChildItem $srcDir -Recurse -Filter *.java | Sort-Object FullName)
if ($sources.Count -eq 0) { throw "No sources in $srcDir" }
Write-BuildLog "Compiling $($sources.Count) patched sources" -Level STEP
$argFile = Join-Path $work 'javac-sources.txt'
# javac @argfile: one quoted path per line, forward slashes (backslashes are escapes in argfiles)
$sources | ForEach-Object { '"' + $_.FullName.Replace('\', '/') + '"' } | Set-Content $argFile -Encoding ASCII
$javacArgs = @($jdk.TargetArgs) + @('-encoding', 'UTF-8', '-g', '-nowarn', '-Xlint:-options',
  '-implicit:none', '-classpath', $baseJar, '-d', $classes, "@$argFile")
Invoke-Native $jdk.Javac $javacArgs

# 3. Overlay onto the unpacked stock jar
Write-BuildLog 'Overlaying compiled classes onto stock jar' -Level STEP
[IO.Compression.ZipFile]::ExtractToDirectory($baseJar, $stage)
Remove-Item (Join-Path $stage 'META-INF\MANIFEST.MF') -Force

$compiled = @(Get-ChildItem $classes -Recurse -Filter *.class)
$outers = $compiled | ForEach-Object {
  $rel = $_.FullName.Substring($classes.Length + 1)
  ($rel -replace '\$.*$', '') -replace '\.class$', ''
} | Sort-Object -Unique
foreach ($o in $outers) {
  # Drop the stock outer class and ALL its inner classes, so no stale stock inner class survives
  $dir = Join-Path $stage (Split-Path $o -Parent)
  $leaf = Split-Path $o -Leaf
  $old = @(Get-ChildItem $dir -Filter '*.class' -ErrorAction SilentlyContinue |
    Where-Object { $_.Name -eq "$leaf.class" -or $_.Name -like "$leaf`$*.class" })
  if ($old.Count -gt 0) {
    Write-BuildLog ("  replace {0} (stock: {1})" -f $o, (($old | ForEach-Object Name) -join ', '))
    $old | Remove-Item -Force
  } else {
    Write-BuildLog "  add     $o (new class)"
  }
}
foreach ($c in $compiled) {
  $dest = Join-Path $stage $c.FullName.Substring($classes.Length + 1)
  New-Item -ItemType Directory -Force (Split-Path $dest -Parent) | Out-Null
  Copy-Item $c.FullName $dest
}
Write-BuildLog "$($compiled.Count) compiled classes overlaid ($($outers.Count) source classes)"

# Extra non-class resources (driver\resources), e.g. the java.sql.Driver service entry the stock jar lacks
$resources = Join-Path $PSScriptRoot 'resources'
foreach ($r in @(Get-ChildItem $resources -Recurse -File -ErrorAction SilentlyContinue)) {
  $rel = $r.FullName.Substring($resources.Length + 1)
  $dest = Join-Path $stage $rel
  if (Test-Path $dest) { throw "Resource $rel would overwrite a stock jar entry" }
  New-Item -ItemType Directory -Force (Split-Path $dest -Parent) | Out-Null
  Copy-Item $r.FullName $dest
  Write-BuildLog "  add     $($rel -replace '\\', '/') (resource)"
}

# 4. Manifest
$manifest = Join-Path $work 'MANIFEST.MF'
Expand-Template -TemplatePath (Join-Path $PSScriptRoot 'osgi\MANIFEST.template.mf') -OutputPath $manifest -Tokens @{
  VERSION     = $Version
  BASE_SHA256 = $BaseJarSha256
  GIT         = Get-GitDescription
  BUILD_DATE  = (Get-Date -Format 'yyyy-MM-dd HH:mm:ss')
  JDK         = $jdk.Version
}

# 5. Package into build\, verify, and only then publish to the output folder
Write-BuildLog 'Packaging jar' -Level STEP
$workJar = Join-Path $work $jarName
Invoke-Native $jdk.Jar @('cfm', $workJar, $manifest, '-C', $stage, '.')

Write-BuildLog 'Verifying jar (offline)' -Level STEP
Invoke-Native $jdk.Javac (@($jdk.TargetArgs) + @('-nowarn', '-Xlint:-options', '-d', $toolsOut, (Join-Path $PSScriptRoot 'tools\VerifyJar.java')))
Invoke-Native $jdk.Java @('-cp', $toolsOut, 'VerifyJar', $workJar, $Version, $classes)

Write-BuildLog 'Running offline regression checks' -Level STEP
Invoke-Native $jdk.Javac (@($jdk.TargetArgs) + @('-nowarn', '-Xlint:-options', '-cp', $workJar, '-d', $toolsOut, (Join-Path $PSScriptRoot 'test\offline\OfflineChecks.java')))
Invoke-Native $jdk.Java @('-cp', ($toolsOut + [IO.Path]::PathSeparator + $workJar), 'OfflineChecks')

Copy-Item $workJar $outJar -Force

$sha = (Get-FileHash $outJar -Algorithm SHA256).Hash
Write-BuildLog "Driver OK: $outJar ($((Get-Item $outJar).Length) bytes, SHA-256 $sha)" -Level STEP
Get-Item $outJar
