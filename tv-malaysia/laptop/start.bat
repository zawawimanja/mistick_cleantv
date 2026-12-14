@echo off
title TV Malaysia
cd /d "%~dp0"

where python >nul 2>nul
if errorlevel 1 (
  echo Python tidak dijumpai.
  echo Install Python dari https://www.python.org/downloads/ kemudian cuba lagi.
  pause
  exit /b 1
)

python server.py
pause
