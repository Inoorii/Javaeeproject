@echo off
REM ============================================================
REM  ThreeTierApp 编译脚本（无需 Maven，只用本机 JDK）
REM  编译 主代码 + 测试代码，输出到 build\classes 与 build\test-classes
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set JUNIT_JAR=%USERPROFILE%\.m2\repository\junit\junit\4.13.1\junit-4.13.1.jar
set HAMCREST_JAR=%USERPROFILE%\.m2\repository\org\hamcrest\hamcrest-core\1.3\hamcrest-core-1.3.jar

if not exist "%JUNIT_JAR%" (
  echo [错误] 未找到 %JUNIT_JAR%
  echo        请先通过 Maven 下载依赖，或修改本脚本中的 JUNIT_JAR 路径。
  exit /b 1
)

if exist build rmdir /s /q build
mkdir build\classes
mkdir build\test-classes

echo [1/2] 编译主代码（entity / dao / service / Application）...
dir /s /b src\main\java\*.java > build\sources.txt
javac -encoding UTF-8 -d build\classes @build\sources.txt
if errorlevel 1 goto :fail

echo [2/2] 编译测试代码（JUnit 4）...
dir /s /b src\test\java\*.java > build\test-sources.txt
javac -encoding UTF-8 -cp "build\classes;%JUNIT_JAR%;%HAMCREST_JAR%" -d build\test-classes @build\test-sources.txt
if errorlevel 1 goto :fail

echo.
echo 编译成功！class 文件位于 build\classes 与 build\test-classes
echo 运行程序： run.cmd        运行自动演示： run.cmd --demo
echo 运行测试： test.cmd
exit /b 0

:fail
echo.
echo 编译失败，请检查上面的错误信息。
exit /b 1
