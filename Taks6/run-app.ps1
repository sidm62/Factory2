#!/usr/bin/env pwsh

Write-Host "Checking if Maven is installed..." -ForegroundColor Cyan

# Check if Maven is in PATH
$mavenCheck = mvn -v 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Maven is not installed or not in PATH!" -ForegroundColor Red
    Write-Host ""
    Write-Host "To fix this, download Maven from: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    Write-Host "Then extract it and add the bin folder to your system PATH" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "For now, trying to use Maven from IntelliJ..." -ForegroundColor Cyan
    pause
    exit 1
}

Write-Host "Maven found: $mavenCheck" -ForegroundColor Green
Write-Host ""

$projectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectDir

Write-Host "Running: mvn clean javafx:run" -ForegroundColor Cyan
Write-Host ""

mvn clean javafx:run

if ($LASTEXITCODE -eq 0) {
    Write-Host "Application ran successfully!" -ForegroundColor Green
} else {
    Write-Host "Application failed with error code: $LASTEXITCODE" -ForegroundColor Red
}

pause

