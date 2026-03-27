#!/bin/bash
# Script to download TFLite object detection models for the Android app

ASSETS_DIR="app/src/main/assets"

echo "============================================================"
echo "TFLite Model Downloader for Object Detection App"
echo "============================================================"
echo ""

# Create assets directory if it doesn't exist
mkdir -p "$ASSETS_DIR"

echo "Available models:"
echo "  1. efficientdet_lite0 - EfficientDet Lite0 (Recommended)"
echo "  2. ssd_mobilenet_v1 - SSD MobileNet V1"
echo ""

read -p "Enter model number (1-2), or 'q' to quit: " choice

if [ "$choice" = "q" ] || [ "$choice" = "Q" ]; then
    echo "Exiting..."
    exit 0
fi

case $choice in
    1)
        URL="https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite"
        FILENAME="efficientdet_lite0.tflite"
        DESC="EfficientDet Lite0"
        ;;
    2)
        URL="https://storage.googleapis.com/download.tensorflow.org/models/tflite/coco_ssd_mobilenet_v1_1.0_quant_2018_06_29.zip"
        FILENAME="ssd_mobilenet_v1_1_metadata_1.tflite"
        DESC="SSD MobileNet V1"
        ;;
    *)
        echo "Invalid choice!"
        exit 1
        ;;
esac

DEST="$ASSETS_DIR/$FILENAME"

if [ -f "$DEST" ]; then
    read -p "File $DEST already exists. Overwrite? (y/n): " overwrite
    if [ "$overwrite" != "y" ] && [ "$overwrite" != "Y" ]; then
        echo "Cancelled."
        exit 0
    fi
fi

echo ""
echo "Downloading $DESC..."
echo "URL: $URL"
echo "Destination: $DEST"

if command -v curl &> /dev/null; then
    curl -L -o "$DEST" "$URL"
elif command -v wget &> /dev/null; then
    wget -O "$DEST" "$URL"
else
    echo "Error: Neither curl nor wget found. Please install one of them."
    exit 1
fi

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Model downloaded successfully!"
    echo "  Location: $DEST"
    echo ""
    echo "Next steps:"
    echo "  1. Rebuild your Android app"
    echo "  2. Run the app and check Logcat for 'ObjectDetector' logs"
else
    echo ""
    echo "✗ Download failed. Please download manually:"
    echo "  URL: $URL"
    echo "  Save as: $DEST"
fi
