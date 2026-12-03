@echo off
REM ============================================================
REM  Experience2 run script
REM  Usage:  run.cmd              -> interactive menu (Application)
REM          run.cmd --demo       -> automatic demo (insert/query/update/delete)
REM          run.cmd TestApp      -> Spring container + CRUD test (实验指导第7条)
REM  Note: run build.cmd first if build\classes does not exist.
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

if not exist build\cp.txt (
  echo build\cp.txt not found, compiling first ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

set /p CP=<build\cp.txt

if /i "%1"=="TestApp"     goto :clsmain

java -cp "%CP%" usts.tp.cs2026.Application %*
goto :eof

:clsmain
java -cp "%CP%" usts.tp.cs2026.%1
goto :eof
