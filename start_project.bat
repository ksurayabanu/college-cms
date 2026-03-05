@echo off
title Polytechnic CMS Launcher
echo Starting Polytechnic CMS project...

echo [1/2] Launching Backend Server...
start "CMS Backend" cmd /k "start_java_backend.bat"

echo [2/2] Launching Frontend Server...
start "CMS Frontend" cmd /k "cd frontend && npm start"

echo.
echo Both services are starting in separate windows.
echo Keep those windows open while working.
pause
