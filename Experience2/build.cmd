@echo off
REM ============================================================
REM  Experience2 compile script (no Maven needed, uses local JDK)
REM  Output: build\classes   Classpath: build\cp.txt
REM ============================================================
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set M2=%USERPROFILE%\.m2\repository
set SP=%M2%\org\springframework

REM ---- MyBatis / MySQL / JSON ----
set MYBATIS=%M2%\org\mybatis\mybatis\3.5.2\mybatis-3.5.2.jar
set MYSQL=%M2%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar
set FASTJSON=%M2%\com\alibaba\fastjson2\fastjson2\2.0.53\fastjson2-2.0.53.jar

REM ---- Spring 5.2.3（实验二新增）----
set SPRING_CONTEXT=%SP%\spring-context\5.2.3.RELEASE\spring-context-5.2.3.RELEASE.jar
set SPRING_CORE=%SP%\spring-core\5.2.3.RELEASE\spring-core-5.2.3.RELEASE.jar
set SPRING_BEANS=%SP%\spring-beans\5.2.3.RELEASE\spring-beans-5.2.3.RELEASE.jar
set SPRING_AOP=%SP%\spring-aop\5.2.3.RELEASE\spring-aop-5.2.3.RELEASE.jar
set SPRING_EXPR=%SP%\spring-expression\5.2.3.RELEASE\spring-expression-5.2.3.RELEASE.jar
set SPRING_JCL=%SP%\spring-jcl\5.2.3.RELEASE\spring-jcl-5.2.3.RELEASE.jar
set SPRING_JDBC=%SP%\spring-jdbc\5.2.3.RELEASE\spring-jdbc-5.2.3.RELEASE.jar
set SPRING_TX=%SP%\spring-tx\5.2.3.RELEASE\spring-tx-5.2.3.RELEASE.jar

REM ---- Spring 与 MyBatis 的整合包 + 连接池（实验二新增）----
set MYBATIS_SPRING=%M2%\org\mybatis\mybatis-spring\3.0.0\mybatis-spring-3.0.0.jar
set DBCP2=%M2%\org\apache\commons\commons-dbcp2\2.13.0\commons-dbcp2-2.13.0.jar
set POOL2=%M2%\org\apache\commons\commons-pool2\2.12.0\commons-pool2-2.12.0.jar
set COMMONS_LOGGING=%M2%\commons-logging\commons-logging\1.3.4\commons-logging-1.3.4.jar

if not exist "%MYBATIS%" (
  echo [ERROR] mybatis jar not found: %MYBATIS%
  echo         Run mvn once to download dependencies.
  exit /b 1
)
if not exist "%SPRING_CONTEXT%" (
  echo [ERROR] spring-context jar not found: %SPRING_CONTEXT%
  echo         Run mvn once to download dependencies.
  exit /b 1
)

set CP=build\classes
set CP=%CP%;%MYBATIS%;%MYSQL%;%FASTJSON%
set CP=%CP%;%SPRING_CONTEXT%;%SPRING_CORE%;%SPRING_BEANS%;%SPRING_AOP%
set CP=%CP%;%SPRING_EXPR%;%SPRING_JCL%;%SPRING_JDBC%;%SPRING_TX%
set CP=%CP%;%MYBATIS_SPRING%;%DBCP2%;%POOL2%;%COMMONS_LOGGING%

if exist build rmdir /s /q build
mkdir build\classes

echo [1/3] compiling main sources ...
dir /s /b src\main\java\*.java > build\sources.txt
javac -encoding UTF-8 -source 8 -target 8 -cp "%CP%" -d build\classes @build\sources.txt 2>build\javac-warnings.txt
if errorlevel 1 goto :fail

echo [2/3] copying resources ...
xcopy /e /i /y /q src\main\resources\* build\classes\ >nul

echo [3/3] writing classpath to build\cp.txt ...
> build\cp.txt echo %CP%

echo.
echo Build OK. Run:  run.cmd              (Application menu)
echo                 run.cmd --demo       (auto demo)
echo                 run.cmd TestApp      (Spring container test, 实验指导第7条)
echo                 test.cmd             (Spring + MyBatis binding test)
exit /b 0

:fail
echo.
echo Build FAILED. See errors above.
exit /b 1
