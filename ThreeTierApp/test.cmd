@echo off
REM ============================================================
REM  ThreeTierApp 测试脚本（JUnit 4，Service 层单元测试）
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set JUNIT_JAR=%USERPROFILE%\.m2\repository\junit\junit\4.13.1\junit-4.13.1.jar
set HAMCREST_JAR=%USERPROFILE%\.m2\repository\org\hamcrest\hamcrest-core\1.3\hamcrest-core-1.3.jar

if not exist build\test-classes (
  echo [提示] 尚未编译，正在自动执行 build.cmd ...
  call build.cmd
  if errorlevel 1 exit /b 1
)

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 ^
     -cp "build\classes;build\test-classes;%JUNIT_JAR%;%HAMCREST_JAR%" ^
     org.junit.runner.JUnitCore usts.tp.cs2026.service.impl.StudentServiceImplTest
endlocal
