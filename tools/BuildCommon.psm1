# Shared helpers for the HAWSER build scripts (driver + Lucee extension).
# Works on Windows PowerShell 5.1 and PowerShell 7+.

Set-StrictMode -Version Latest

Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem

function Get-ProjectRoot {
  Split-Path $PSScriptRoot -Parent
}

function Write-BuildLog {
  # Writes to the console and appends to the build log ($env:HAWSER_BUILD_LOG).
  param(
    [Parameter(Mandatory, Position = 0)][AllowEmptyString()][string]$Message,
    [ValidateSet('INFO', 'WARN', 'ERROR', 'STEP')][string]$Level = 'INFO'
  )
  $line = '{0} [{1}] {2}' -f (Get-Date -Format 'yyyy-MM-dd HH:mm:ss'), $Level, $Message
  switch ($Level) {
    'STEP' { Write-Host $line -ForegroundColor Cyan }
    'WARN' { Write-Host $line -ForegroundColor Yellow }
    'ERROR' { Write-Host $line -ForegroundColor Red }
    default { Write-Host $line }
  }
  if ($env:HAWSER_BUILD_LOG) {
    $dir = Split-Path $env:HAWSER_BUILD_LOG -Parent
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Force $dir | Out-Null }
    Add-Content -Path $env:HAWSER_BUILD_LOG -Value $line -Encoding UTF8
  }
}

function Get-ProjectVersion {
  # Reads the single source of truth: <root>\VERSION (x.y.z).
  $file = Join-Path (Get-ProjectRoot) 'VERSION'
  $v = (Get-Content $file -Raw).Trim()
  Assert-Version $v
  $v
}

function Assert-Version {
  param([Parameter(Mandatory)][string]$Version)
  if ($Version -notmatch '^\d+\.\d+\.\d+$') {
    throw "Version '$Version' is not x.y.z. OSGi Bundle-Version and the Lucee extension version must be plain numeric."
  }
}

function Resolve-Jdk {
  # Order: -JdkHome, $env:HAWSER_JDK_HOME, $env:JAVA_HOME, javac on PATH.
  param([string]$JdkHome)
  $candidates = @($JdkHome, $env:HAWSER_JDK_HOME, $env:JAVA_HOME) | Where-Object { $_ }
  $javac = $null
  foreach ($c in $candidates) {
    $p = Join-Path $c 'bin\javac.exe'
    if (Test-Path $p) { $javac = $p; break }
  }
  if (-not $javac) {
    $cmd = Get-Command javac -ErrorAction SilentlyContinue
    if ($cmd) { $javac = $cmd.Source }
  }
  if (-not $javac) { throw 'No JDK found. Set HAWSER_JDK_HOME (or JAVA_HOME) to a JDK 8+ install, or pass -JdkHome.' }
  $bin = Split-Path $javac -Parent
  # JDK 8 javac prints its version to stderr; under 'Stop' on PowerShell 5.1 that would throw
  $ErrorActionPreference = 'Continue'
  # .ToString() unwraps stderr ErrorRecords to their plain text (Out-String would add PS error decoration)
  $verText = ((& $javac -version 2>&1 | ForEach-Object { $_.ToString() }) -join ' ').Trim()
  if ($verText -notmatch 'javac\s+(\d+)(?:\.(\d+))?') { throw "Cannot parse javac version: $verText" }
  $major = [int]$Matches[1]
  if ($major -eq 1) { $major = [int]$Matches[2] }
  [pscustomobject]@{
    Home    = Split-Path $bin -Parent
    Javac   = $javac
    Jar     = Join-Path $bin 'jar.exe'
    Java    = Join-Path $bin 'java.exe'
    Major   = $major
    Version = $verText
    # Java 8 bytecode: the driver must also run on ColdFusion 10 (Java 8).
    TargetArgs = $(if ($major -le 8) { @('-source', '1.8', '-target', '1.8') } else { @('--release', '8') })
  }
}

function Invoke-Native {
  # Runs an executable, logs its output, throws on non-zero exit.
  param(
    [Parameter(Mandatory)][string]$FilePath,
    [string[]]$ArgumentList = @(),
    [string]$WorkingDirectory
  )
  Write-BuildLog ('> {0} {1}' -f (Split-Path $FilePath -Leaf), ($ArgumentList -join ' '))
  if ($WorkingDirectory) { Push-Location $WorkingDirectory }
  # Native tools write warnings to stderr; on Windows PowerShell 5.1 that would be a
  # terminating error under 'Stop'. The exit code is the real success signal.
  $ErrorActionPreference = 'Continue'
  try {
    $out = & $FilePath @ArgumentList 2>&1
    $code = $LASTEXITCODE
  } finally {
    if ($WorkingDirectory) { Pop-Location }
  }
  foreach ($l in $out) { Write-BuildLog ('  ' + $l.ToString()) }
  if ($code -ne 0) { throw "$(Split-Path $FilePath -Leaf) exited with code $code" }
}

function Reset-Directory {
  param([Parameter(Mandatory)][string]$Path)
  if (Test-Path $Path) { Remove-Item $Path -Recurse -Force }
  New-Item -ItemType Directory -Force $Path | Out-Null
}

function Expand-Template {
  # Replaces @TOKEN@ placeholders; fails if any placeholder is left over.
  param(
    [Parameter(Mandatory)][string]$TemplatePath,
    [Parameter(Mandatory)][hashtable]$Tokens,
    [Parameter(Mandatory)][string]$OutputPath
  )
  $text = Get-Content $TemplatePath -Raw
  foreach ($k in $Tokens.Keys) { $text = $text.Replace("@$k@", [string]$Tokens[$k]) }
  $left = [regex]::Matches($text, '@[A-Z0-9_]+@') | ForEach-Object { $_.Value } | Select-Object -Unique
  if ($left) { throw "Unresolved template tokens in ${TemplatePath}: $($left -join ', ')" }
  # Manifests: CRLF line endings and a trailing newline (the jar tool drops an unterminated last line).
  $text = ($text -replace "`r?`n", "`r`n").TrimEnd() + "`r`n"
  [IO.File]::WriteAllText($OutputPath, $text, (New-Object Text.UTF8Encoding $false))
}

function ConvertFrom-ManifestText {
  # Parses JAR manifest text (main section) into an ordered hashtable, joining 72-byte continuation lines.
  param([Parameter(Mandatory)][string]$Text)
  $joined = $Text -replace "`r?`n ", ''
  $h = [ordered]@{}
  foreach ($line in ($joined -split "`r?`n")) {
    if ($line -eq '') { break }
    $i = $line.IndexOf(': ')
    if ($i -gt 0) { $h[$line.Substring(0, $i)] = $line.Substring($i + 2) }
  }
  $h
}

function Read-ZipEntryText {
  param([Parameter(Mandatory)][string]$ZipPath, [Parameter(Mandatory)][string]$EntryName)
  $zip = [IO.Compression.ZipFile]::OpenRead($ZipPath)
  try {
    $e = $zip.GetEntry($EntryName)
    if (-not $e) { return $null }
    $r = New-Object IO.StreamReader($e.Open(), [Text.Encoding]::UTF8)
    try { $r.ReadToEnd() } finally { $r.Dispose() }
  } finally { $zip.Dispose() }
}

function Get-ZipEntryName {
  param([Parameter(Mandatory)][string]$ZipPath)
  $zip = [IO.Compression.ZipFile]::OpenRead($ZipPath)
  try { $zip.Entries | ForEach-Object { $_.FullName } } finally { $zip.Dispose() }
}

function Get-GitDescription {
  # Short commit hash (+ "-dirty") for stamping builds; "nogit" outside a repo.
  $root = Get-ProjectRoot
  $git = Get-Command git -ErrorAction SilentlyContinue
  if (-not $git) { return 'nogit' }
  # git writes "not a git repository" to stderr; under 'Stop' on PowerShell 5.1 that would throw
  $ErrorActionPreference = 'Continue'
  $hash = & git -C $root rev-parse --short HEAD 2>$null
  if ($LASTEXITCODE -ne 0 -or -not $hash) { return 'nogit' }
  $dirty = & git -C $root status --porcelain 2>$null
  if ($dirty) { "$hash-dirty" } else { $hash }
}

Export-ModuleMember -Function *
