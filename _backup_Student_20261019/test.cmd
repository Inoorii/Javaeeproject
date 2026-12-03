@echo off
REM ============================================================
REM  MybatisBaseApp unit test script (JUnit 4)
REM  Runs MapperBindingTest: checks every Mapper method has a
REM  matching statement in the XML (no database required).
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set M2=%USERPROFILE%\.m2\repository
set MYBATIS=%M2%\org\mybatis\mybatis\3.5.13\mybatis-3.5.13.jar
set MYSQL=%M2%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar
set FASTJSON=%M2%\com\alibaba\fastjson2\fastjson2\2.0.53\fastjson2-2.0.53.jar
set JUNIT=%M2%\junit\junit\4.13.1\junit-4.13.1.jar
set HAMCREST=%M2%\org\hamcrest\hamcrest-core\1.3\hamcrest-core-1.3.jar

if not exist build\classes (
  echo build\classes not found, compiling first ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

if exist build\test-classes rmdir /s /q build\test-classes
mkdir build\test-classes

echo [1/2] compiling test sources ...
dir /s /b src\test\java\*.java > build\test-sources.txt
javac -encoding UTF-8 -cp "build\classes;%MYBATIS%;%MYSQL%;%FASTJSON%;%JUNIT%;%HAMCREST%" -d build\test-classes @build\test-sources.txt
if errorlevel 1 goto :fail

echo [2/2] running tests ...
java -cp "build\classes;build\test-classes;%MYBATIS%;%MYSQL%;%FASTJSON%;%JUNIT%;%HAMCREST%" org.junit.runner.JUnitCore usts.tp.cs2026.MapperBindingTest
if errorlevel 1 goto :fail

echo.
echo Tests OK.
exit /b 0

:fail
echo.
echo Tests FAILED. See errors above.
exit /b 1
