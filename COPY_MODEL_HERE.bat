@echo off
echo ============================================================
echo COPY MODEL FILE TO ASSETS FOLDER
echo ============================================================
echo.
echo This script will help you copy the model file.
echo.
echo STEP 1: Make sure you have downloaded the file:
echo    efficientdet_lite0.tflite
echo    (from: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite)
echo.
pause

set ASSETS_DIR=app\src\main\assets
set MODEL_NAME=efficientdet_lite0.tflite
set DOWNLOADS_DIR=%USERPROFILE%\Downloads

echo.
echo STEP 2: Checking if file exists in Downloads...
if exist "%DOWNLOADS_DIR%\%MODEL_NAME%" (
    echo Found file in Downloads!
    echo.
    echo Copying to assets folder...
    if not exist "%ASSETS_DIR%" mkdir "%ASSETS_DIR%"
    copy "%DOWNLOADS_DIR%\%MODEL_NAME%" "%ASSETS_DIR%\%MODEL_NAME%"
    
    if exist "%ASSETS_DIR%\%MODEL_NAME%" (
        echo.
        echo ============================================================
        echo SUCCESS! File copied successfully!
        echo ============================================================
        echo.
        echo Location: %ASSETS_DIR%\%MODEL_NAME%
        echo.
        dir "%ASSETS_DIR%\%MODEL_NAME%"
        echo.
        echo NEXT STEP: Rebuild your project in Android Studio:
        echo   1. Build -^> Clean Project
        echo   2. Build -^> Rebuild Project
        echo   3. Run the app
    ) else (
        echo.
        echo ERROR: Copy failed!
        echo Please copy manually:
        echo   From: %DOWNLOADS_DIR%\%MODEL_NAME%
        echo   To: %CD%\%ASSETS_DIR%\%MODEL_NAME%
    )
) else (
    echo.
    echo File not found in Downloads folder.
    echo.
    echo Please:
    echo 1. Download the file first from:
    echo    https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
    echo 2. Save it to: %DOWNLOADS_DIR%
    echo 3. Run this script again
    echo.
    echo OR manually copy the file to:
    echo    %CD%\%ASSETS_DIR%\%MODEL_NAME%
)

echo.
pause
