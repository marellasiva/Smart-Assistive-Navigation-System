@echo off
echo ============================================================
echo Downloading TFLite Model for Object Detection
echo ============================================================
echo.

set ASSETS_DIR=app\src\main\assets
set MODEL_URL=https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
set MODEL_FILE=efficientdet_lite0.tflite

REM Create assets directory if it doesn't exist
if not exist "%ASSETS_DIR%" mkdir "%ASSETS_DIR%"

echo Downloading model file...
echo URL: %MODEL_URL%
echo Destination: %ASSETS_DIR%\%MODEL_FILE%
echo.

REM Try using PowerShell to download
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%MODEL_URL%' -OutFile '%ASSETS_DIR%\%MODEL_FILE%'}"

if exist "%ASSETS_DIR%\%MODEL_FILE%" (
    echo.
    echo SUCCESS! Model file downloaded.
    echo Location: %ASSETS_DIR%\%MODEL_FILE%
    echo.
    echo Next steps:
    echo 1. Rebuild your Android app in Android Studio
    echo 2. Run the app again
) else (
    echo.
    echo Download failed. Please download manually:
    echo 1. Open this URL in your browser:
    echo    %MODEL_URL%
    echo 2. Save the file as: %ASSETS_DIR%\%MODEL_FILE%
    echo 3. Rebuild the app in Android Studio
)

pause
