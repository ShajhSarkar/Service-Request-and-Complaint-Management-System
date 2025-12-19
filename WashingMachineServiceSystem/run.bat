@echo off
cd /d "%~dp0"

echo ========================================
echo   WASHING MACHINE SERVICE SYSTEM
echo ========================================
echo.

echo Step 1: Cleaning previous compilation...
if exist bin rmdir /s /q bin
mkdir bin

echo Step 2: Compiling Java files step by step...

echo   - Compiling models...
javac -d bin src\com\service\models\*.java
if errorlevel 1 goto :error

echo   - Compiling db...
javac -d bin -cp "lib\mysql-connector-j-9.4.0.jar;bin" src\com\service\db\*.java
if errorlevel 1 goto :error

echo   - Compiling dao...
javac -d bin -cp "lib\mysql-connector-j-9.4.0.jar;bin" src\com\service\dao\*.java
if errorlevel 1 goto :error

echo   - Compiling view...
javac -d bin -cp "lib\mysql-connector-j-9.4.0.jar;bin" src\com\service\view\*.java
if errorlevel 1 goto :error

echo   - Compiling main...
javac -d bin -cp "lib\mysql-connector-j-9.4.0.jar;bin" src\com\service\Main.java
if errorlevel 1 goto :error

echo.
echo ========================================
echo   COMPILATION SUCCESSFUL!
echo ========================================
echo.

echo Step 3: Running program...
java -cp "bin;lib\mysql-connector-j-9.4.0.jar" com.service.Main

echo.
echo ========================================
pause
exit /b 0

:error
echo.
echo ========================================
echo   COMPILATION FAILED. Check errors above.
echo ========================================
echo.
pause
exit /b 1