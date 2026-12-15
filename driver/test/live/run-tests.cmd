@echo off
rem ---------------------------------------------------------------------------
rem  Runs the live driver tests against UniVerse. Compiles them first.
rem
rem    run-tests.cmd            run every test
rem    run-tests.cmd setup      create the throwaway test table first, then run
rem    run-tests.cmd quick      only TestDrainLoop and TestLaterFixes
rem
rem  THESE TESTS WRITE TO UNIVERSE. Point them at a test account and table only.
rem  The password is asked for each run and is never saved. To skip the prompt,
rem  set U2_PASSWORD in the window before you run this.
rem
rem  Change the settings below, or set the same names in the window beforehand.
rem ---------------------------------------------------------------------------
setlocal

if not defined U2_HOST    set "U2_HOST=192.168.11.50"
if not defined U2_PORT    set "U2_PORT=31438"
if not defined U2_ACCOUNT set "U2_ACCOUNT=WWWSMP"
if not defined U2_USER    set "U2_USER=root"
if not defined U2_FILE    set "U2_FILE=JDBCTEST"
if not defined U2_ID      set "U2_ID=002"
rem  Optional: a file and a DATE column in it, for the date check in TestLaterFixes.
rem  JDBCTEST has TEST_DATE once it is added to its dictionary (README) or made by "setup":
rem  set U2_DATEFILE=JDBCTEST and U2_DATECOL=TEST_DATE.
if not defined U2_DATEFILE set "U2_DATEFILE="
if not defined U2_DATECOL  set "U2_DATECOL="
rem  Optional: full path of the driver jar. Default is dist\<VERSION>\ in this repo.
if not defined U2_JAR     set "U2_JAR="

set "HERE=%~dp0"
for %%I in ("%HERE%..\..\..") do set "ROOT=%%~fI"
set "OUT=%ROOT%\build\live-tests"

if not defined U2_JAR (
  set /p VER=<"%ROOT%\VERSION"
)
if not defined U2_JAR set "U2_JAR=%ROOT%\dist\%VER%\com.rs.u2.jdbc-%VER%.jar"

if not exist "%U2_JAR%" (
  echo Driver jar not found: %U2_JAR%
  echo Build it first with build.ps1 in the repo root, or set U2_JAR to the jar to test.
  exit /b 2
)

set "JAVAC=javac"
set "JAVA=java"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" (
  set "JAVAC=%JAVA_HOME%\bin\javac.exe"
  set "JAVA=%JAVA_HOME%\bin\java.exe"
)
"%JAVAC%" -version >nul 2>&1
if errorlevel 1 (
  echo javac not found. Install a JDK, or set JAVA_HOME to one.
  exit /b 2
)

echo Jar:     %U2_JAR%
echo Server:  %U2_HOST%:%U2_PORT%  account %U2_ACCOUNT%  user %U2_USER%
echo Table:   %U2_FILE%  record %U2_ID%
echo.

if not exist "%OUT%" mkdir "%OUT%"
rem  javac on Windows does not expand *.java itself, so list the files for it.
set "SRCS="
for %%F in ("%HERE%*.java") do call set SRCS=%%SRCS%% "%%~fF"
"%JAVAC%" -nowarn -encoding UTF-8 -d "%OUT%" -classpath "%U2_JAR%" %SRCS%
if errorlevel 1 (
  echo Compile failed.
  exit /b 2
)

if not defined U2_PASSWORD (
  for /f "usebackq delims=" %%P in (`powershell -NoProfile -Command "$s = Read-Host 'Password for %U2_USER%' -AsSecureString; [Runtime.InteropServices.Marshal]::PtrToStringAuto([Runtime.InteropServices.Marshal]::SecureStringToBSTR($s))"`) do set "U2_PASSWORD=%%P"
)
if not defined U2_PASSWORD (
  echo No password given.
  exit /b 2
)

set "CP=%OUT%;%U2_JAR%"
rem  The older tests write a driver trace file into the current folder; keep those out of the repo.
cd /d "%OUT%"
set "FAILED="

if /i "%~1"=="setup" (
  echo ===== CreateTestTable =====
  "%JAVA%" -cp "%CP%" CreateTestTable %U2_HOST% %U2_PORT% %U2_ACCOUNT% %U2_USER% "%U2_PASSWORD%" %U2_FILE%
  if errorlevel 1 (
    echo CreateTestTable failed. If the table already exists, run without "setup".
    exit /b 1
  )
  echo.
)

call :run TestDrainLoop
if /i not "%~1"=="quick" (
  call :run TestUniJDBC
  call :run TestRealUpdate
  call :run TestPreparedLikeCF
)
call :run TestLaterFixes %U2_DATEFILE% %U2_DATECOL%

echo.
if defined FAILED (
  echo ===== FAILED:%FAILED% =====
  exit /b 1
)
echo ===== ALL TEST PROGRAMS PASSED =====
exit /b 0

:run
echo ===== %1 =====
"%JAVA%" -cp "%CP%" %1 %U2_HOST% %U2_PORT% %U2_ACCOUNT% %U2_USER% "%U2_PASSWORD%" %U2_FILE% %U2_ID% %2 %3
if errorlevel 1 set "FAILED=%FAILED% %1"
echo.
exit /b 0
