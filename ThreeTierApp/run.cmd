@echo off
REM ============================================================
REM  ThreeTierApp 运行脚本（入口类 usts.tp.cs2026.Main）
REM  用法：
REM     run.cmd           进入交互式菜单（需键盘输入）
REM     run.cmd --demo    自动演示增删改查全过程（无需键盘输入）
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

if not exist build\classes\usts\tp\cs2026\Main.class (
  echo [提示] 尚未编译，正在自动执行 build.cmd ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 ^
     -cp build\classes usts.tp.cs2026.Main %*
endlocal
