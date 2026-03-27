@echo off
echo ============================================================
echo TFLite Model Downloader - WORKING VERSION
echo ============================================================
echo.
echo This script will download the model from GitHub (working link)
echo.

set ASSETS_DIR=app\src\main\assets
set MODEL_NAME=efficientdet_lite0.tflite
set GITHUB_URL=https://github.com/schu-lab/Tensorflow-Object-Detection/raw/main/efficientdet_lite0.tflite

REM Create assets directory if it doesn't exist
if not exist "%ASSETS_DIR%" (
    echo Creating assets folder...
    mkdir "%ASSETS_DIR%"
)

echo.
echo Downloading from GitHub (working link)...
echo URL: %GITHUB_URL%
echo Destination: %ASSETS_DIR%\%MODEL_NAME%
echo.

REM Download using PowerShell
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; try { Invoke-WebRequest -Uri '%GITHUB_URL%' -OutFile '%ASSETS_DIR%\%MODEL_NAME%' -UseBasicParsing; Write-Host 'Download successful!' } catch { Write-Host 'Download failed. Error:' $_.Exception.Message } }"

echo.
if exist "%ASSETS_DIR%\%MODEL_NAME%" (
    echo ============================================================
    echo SUCCESS! Model file downloaded!
    echo ============================================================
    echo.
    echo File location: %ASSETS_DIR%\%MODEL_NAME%
    echo.
    dir "%ASSETS_DIR%\%MODEL_NAME%"
    echo.
    echo NEXT STEPS:
    echo 1. Open Android Studio
    echo 2. Build -^> Clean Project
    echo 3. Build -^> Rebuild Project
    echo 4. Run the app
    echo.
) else (
    echo ============================================================
    echo Download failed!
    echo ============================================================
    echo.
    echo Please download manually:
    echo.
    echo 1. Open your browser
    echo 2. Go to: %GITHUB_URL%
    echo 3. The file will download automatically
    echo 4. Copy it to: %CD%\%ASSETS_DIR%\%MODEL_NAME%
    echo.
    echo OR try alternative link:
    echo https://tfhub.dev/tensorflow/lite-model/ssd_mobilenet_v1/1/metadata/1
    echo.
)

echo.
pause
