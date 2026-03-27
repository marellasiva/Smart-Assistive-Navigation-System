@echo off
echo ============================================================
echo TFLite Model Downloader - Simple Version
echo ============================================================
echo.
echo This script will help you download the model file.
echo.
pause

set ASSETS_PATH=app\src\main\assets
set MODEL_NAME=efficientdet_lite0.tflite

echo.
echo Step 1: Checking assets folder...
if not exist "%ASSETS_PATH%" (
    echo Creating assets folder...
    mkdir "%ASSETS_PATH%"
)

echo.
echo Step 2: Please download the model manually:
echo.
echo URL: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
echo.
echo Instructions:
echo 1. Copy the URL above
echo 2. Paste it in your browser
echo 3. Save the file to: %CD%\%ASSETS_PATH%\%MODEL_NAME%
echo.
echo OR download to your Downloads folder, then we'll move it.
echo.

pause

echo.
echo Step 3: Checking if file exists...
if exist "%ASSETS_PATH%\%MODEL_NAME%" (
    echo.
    echo SUCCESS! Model file found at: %ASSETS_PATH%\%MODEL_NAME%
    echo.
    echo File size:
    dir "%ASSETS_PATH%\%MODEL_NAME%"
    echo.
    echo Next: Rebuild your project in Android Studio!
) else (
    echo.
    echo File not found. Please:
    echo 1. Download from the URL shown above
    echo 2. Save it as: %ASSETS_PATH%\%MODEL_NAME%
    echo 3. Run this script again to verify
)

echo.
pause
