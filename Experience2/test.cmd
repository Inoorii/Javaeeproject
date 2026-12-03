@echo off
REM ============================================================
REM  Experience2 unit test script (JUnit 5)
REM  Runs MapperBindingTest: starts the Spring container and checks
REM  that every Mapper method has a matching statement in the XML.
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set M2=%USERPROFILE%\.m2\repository
set JUNIT_API=%M2%\org\junit\jupiter\junit-jupiter-api\5.11.4\junit-jupiter-api-5.11.4.jar
set JUNIT_CONSOLE=%M2%\org\junit\platform\junit-platform-console-standalone\1.11.4\junit-platform-console-standalone-1.11.4.jar
set OPENTEST=%M2%\org\opentest4j\opentest4j\1.3.0\opentest4j-1.3.0.jar
set APIGUARDIAN=%M2%\org\apiguardian\apiguardian-api\1.1.2\apiguardian-api-1.1.2.jar
set PLATFORM_COMMONS=%M2%\org\junit\platform\junit-platform-commons\1.11.4\junit-platform-commons-1.11.4.jar

if not exist build\cp.txt (
  echo build\cp.txt not found, compiling first ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

set /p CP=<build\cp.txt
set TESTCP=%CP%;build\test-classes;%JUNIT_API%;%OPENTEST%;%APIGUARDIAN%;%PLATFORM_COMMONS%

if exist build\test-classes rmdir /s /q build\test-classes
mkdir build\test-classes

echo [1/2] compiling test sources ...
dir /s /b src\test\java\*.java > build\test-sources.txt
javac -encoding UTF-8 -source 8 -target 8 -cp "%TESTCP%" -d build\test-classes @build\test-sources.txt 2>build\javac-test-warnings.txt
if errorlevel 1 goto :fail

if not exist "%JUNIT_CONSOLE%" (
  echo [SKIP] junit-platform-console-standalone not found in local repository.
  echo        Run: mvn -q test
  exit /b 0
)

echo [2/2] running tests ...
java -jar "%JUNIT_CONSOLE%" execute --class-path "%TESTCP%" --select-class=usts.tp.cs2026.MapperBindingTest --details=tree
if errorlevel 1 goto :fail

echo.
echo Tests OK.
exit /b 0

:fail
echo.
echo Tests FAILED.
exit /b 1
