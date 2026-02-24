@echo off
cd /d "%~dp0"
call mvn clean javafx:run
pause

