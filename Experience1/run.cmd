@echo off
REM ============================================================
REM  MybatisBaseApp run script
REM  Usage:  run.cmd          -> interactive menu
REM          run.cmd --demo   -> automatic demo (insert/query/update/delete)
REM  Note: run build.cmd first if build\classes does not exist.
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set M2=%USERPROFILE%\.m2\repository
set CP=build\classes;%M2%\org\mybatis\mybatis\3.5.13\mybatis-3.5.13.jar;%M2%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar;%M2%\com\alibaba\fastjson2\fastjson2\2.0.53\fastjson2-2.0.53.jar

if not exist build\classes (
  echo build\classes not found, compiling first ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

java -cp "%CP%" usts.tp.cs2026.utils.Application %*
