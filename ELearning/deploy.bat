@echo off
echo ========================================
echo     E-Learning Project Deployer
echo ========================================

echo.
echo [1/4] Cleaning project...
call mvn clean
if %errorlevel% neq 0 (
    echo ERROR: Maven clean failed!
    pause
    exit /b 1
)

echo.
echo [2/4] Building WAR file...
call mvn package -DskipTests
if %errorlevel% neq 0 (
    echo ERROR: Maven build failed!
    pause
    exit /b 1
)

echo.
echo [3/4] Stopping Tomcat...
call C:\Tomcat\apache-tomcat-9.0.117\bin\shutdown.bat
timeout /t 4 /nobreak >nul

echo.
echo [3/4] Removing old deployment...
if exist "C:\Tomcat\apache-tomcat-9.0.117\webapps\ELearning-0.0.1-SNAPSHOT.war" (
    del "C:\Tomcat\apache-tomcat-9.0.117\webapps\ELearning-0.0.1-SNAPSHOT.war"
)
if exist "C:\Tomcat\apache-tomcat-9.0.117\webapps\ELearning-0.0.1-SNAPSHOT" (
    rmdir /s /q "C:\Tomcat\apache-tomcat-9.0.117\webapps\ELearning-0.0.1-SNAPSHOT"
)

echo.
echo [4/4] Copying new WAR to Tomcat...
copy "target\ELearning-0.0.1-SNAPSHOT.war" "C:\Tomcat\apache-tomcat-9.0.117\webapps\"
if %errorlevel% neq 0 (
    echo ERROR: WAR copy failed! Check if target folder exists.
    pause
    exit /b 1
)

echo.
echo [4/4] Starting Tomcat...
start "" "C:\Tomcat\apache-tomcat-9.0.117\bin\startup.bat"

echo.
echo ========================================
echo   Build successful! Waiting for startup...
echo ========================================
timeout /t 5 /nobreak >nul

echo.
echo   Open in browser:
echo   http://localhost:8081/ELearning-0.0.1-SNAPSHOT/login
echo.
echo ========================================
pause
