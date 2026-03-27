# PowerShell script to verify model file location
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "TFLite Model File Verification" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$assetsPath = "app\src\main\assets"
$modelFile = "efficientdet_lite0.tflite"
$fullPath = Join-Path $assetsPath $modelFile

Write-Host "Checking for model file..." -ForegroundColor Yellow
Write-Host "Expected location: $fullPath" -ForegroundColor Gray
Write-Host ""

if (Test-Path $fullPath) {
    $fileInfo = Get-Item $fullPath
    Write-Host "✅ SUCCESS! Model file found!" -ForegroundColor Green
    Write-Host ""
    Write-Host "File Details:" -ForegroundColor Cyan
    Write-Host "  Name: $($fileInfo.Name)" -ForegroundColor White
    Write-Host "  Size: $([math]::Round($fileInfo.Length / 1MB, 2)) MB" -ForegroundColor White
    Write-Host "  Path: $($fileInfo.FullName)" -ForegroundColor White
    Write-Host ""
    
    if ($fileInfo.Length -lt 1000000) {
        Write-Host "⚠️  WARNING: File size is very small. File may be corrupted." -ForegroundColor Yellow
        Write-Host "   Expected size: ~6-7 MB" -ForegroundColor Yellow
    } else {
        Write-Host "✅ File size looks good!" -ForegroundColor Green
    }
} else {
    Write-Host "❌ ERROR: Model file NOT found!" -ForegroundColor Red
    Write-Host ""
    Write-Host "The file should be at:" -ForegroundColor Yellow
    Write-Host "  $fullPath" -ForegroundColor White
    Write-Host ""
    Write-Host "To fix this:" -ForegroundColor Yellow
    Write-Host "1. Download from: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite" -ForegroundColor Cyan
    Write-Host "2. Save it to: $assetsPath\" -ForegroundColor Cyan
    Write-Host "3. Name it: $modelFile" -ForegroundColor Cyan
    Write-Host ""
    
    # Check if assets folder exists
    if (Test-Path $assetsPath) {
        Write-Host "✅ Assets folder exists" -ForegroundColor Green
        Write-Host "Files in assets folder:" -ForegroundColor Yellow
        Get-ChildItem $assetsPath | ForEach-Object {
            Write-Host "  - $($_.Name)" -ForegroundColor White
        }
    } else {
        Write-Host "❌ Assets folder does not exist!" -ForegroundColor Red
        Write-Host "Creating assets folder..." -ForegroundColor Yellow
        New-Item -ItemType Directory -Path $assetsPath -Force | Out-Null
        Write-Host "✅ Assets folder created" -ForegroundColor Green
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Press any key to exit..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
