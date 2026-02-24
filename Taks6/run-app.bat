@echo off
REM Run the Dictionary application with proper JavaFX module paths
cd /d "%~dp0"

REM Clean and build
echo Building project...
mvn clean package -DskipTests

if errorlevel 1 (
    echo Build failed!
    pause
    exit /b 1
)

echo Build successful! Running application...

REM Run with javafx-maven-plugin
mvn javafx:run

pause

