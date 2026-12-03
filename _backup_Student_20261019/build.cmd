@echo off
REM ============================================================
REM  MybatisBaseApp compile script (no Maven needed, uses local JDK)
REM  Output: build\classes
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set M2=%USERPROFILE%\.m2\repository
set MYBATIS=%M2%\org\mybatis\mybatis\3.5.13\mybatis-3.5.13.jar
set MYSQL=%M2%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar
set FASTJSON=%M2%\com\alibaba\fastjson2\fastjson2\2.0.53\fastjson2-2.0.53.jar

if not exist "%MYBATIS%" (
  echo [ERROR] mybatis jar not found: %MYBATIS%
  echo         Run "mvn -pl MybatisBaseApp -am compile" once to download dependencies.
  exit /b 1
)

if exist build rmdir /s /q build
mkdir build\classes

echo [1/2] compiling main sources ...
dir /s /b src\main\java\*.java > build\sources.txt
javac -encoding UTF-8 -cp "%MYBATIS%;%MYSQL%;%FASTJSON%" -d build\classes @build\sources.txt
if errorlevel 1 goto :fail

echo [2/2] copying resources ...
xcopy /e /i /y /q src\main\resources\* build\classes\ >nul

echo.
echo Build OK. Run:  run.cmd        (menu)
echo                 run.cmd --demo (auto demo)
exit /b 0

:fail
echo.
echo Build FAILED. See errors above.
exit /b 1
