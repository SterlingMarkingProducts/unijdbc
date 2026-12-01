<#
.SYNOPSIS
  HAWSER release pipeline: builds the patched UniJDBC driver jar, then the Lucee extension around it.

.DESCRIPTION
  Output goes to dist\<version>\:
    com.rs.u2.jdbc-<version>.jar   OSGi driver bundle (also usable as a plain jar on CF10)
    universe-<version>.lex         Lucee extension (upload in Server Admin, or drop in lucee-server\deploy)
    SHA256SUMS.txt                 hashes of both
    build.log                      full log of the run

  Version comes from the VERSION file (or -Version). A released version is never overwritten
  unless -Force, so bump VERSION for every change you intend to deploy.

.EXAMPLE
  .\build.ps1
.EXAMPLE
  .\build.ps1 -Force          # rebuild the current VERSION in place (local testing)
.EXAMPLE
  .\build.ps1 -Test           # build, then install into a throwaway Lucee and run the CFML checks
.EXAMPLE
  .\build.ps1 -WhatIf

.PARAMETER Test
  After packaging, run lucee-extension\test\Test-Extension.ps1 (downloads Lucee Express once, ~78 MB).
#>
[CmdletBinding(SupportsShouldProcess)]
param(
  [string]$Version,
  [string]$JdkHome,
  [switch]$Force,
  [switch]$Test
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Import-Module (Join-Path $PSScriptRoot 'tools\BuildCommon.psm1') -Force

if (-not $Version) { $Version = Get-ProjectVersion }
Assert-Version $Version
$dist = Join-Path $PSScriptRoot "dist\$Version"

if ((Test-Path $dist) -and (Get-ChildItem $dist -Filter '*.lex') -and -not $Force) {
  throw "dist\$Version already contains a release. Bump VERSION, or pass -Force to rebuild it."
}
if (-not $PSCmdlet.ShouldProcess($dist, "Build release $Version")) { return }

if (-not (Test-Path $dist)) { New-Item -ItemType Directory -Force $dist | Out-Null }
$oldLog = $env:HAWSER_BUILD_LOG
$env:HAWSER_BUILD_LOG = Join-Path $dist 'build.log'
if (Test-Path $env:HAWSER_BUILD_LOG) { Remove-Item $env:HAWSER_BUILD_LOG -Force }

try {
  Write-BuildLog "HAWSER release $Version (source $(Get-GitDescription)) on $env:COMPUTERNAME by $env:USERNAME" -Level STEP
  $common = @{ Version = $Version; Force = $Force }
  if ($JdkHome) { $common.JdkHome = $JdkHome }

  $jar = & (Join-Path $PSScriptRoot 'driver\build.ps1') @common
  $lex = & (Join-Path $PSScriptRoot 'lucee-extension\build.ps1') @common -DriverJar $jar.FullName

  $sums = Join-Path $dist 'SHA256SUMS.txt'
  @($jar, $lex) | ForEach-Object {
    '{0}  {1}' -f (Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLower(), $_.Name
  } | Set-Content $sums -Encoding ASCII

  if ($Test) {
    & (Join-Path $PSScriptRoot 'lucee-extension\test\Test-Extension.ps1') -Version $Version
  }

  Write-BuildLog "Release $Version ready in $dist" -Level STEP
  Get-ChildItem $dist | ForEach-Object { Write-BuildLog ('  {0,-32} {1,9} bytes' -f $_.Name, $_.Length) }
} catch {
  Write-BuildLog $_.Exception.Message -Level ERROR
  throw
} finally {
  $env:HAWSER_BUILD_LOG = $oldLog
}
