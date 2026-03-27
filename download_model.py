#!/usr/bin/env python3
"""
Script to download TFLite object detection models for the Android app.
This script helps download the required model files automatically.
"""

import os
import urllib.request
import sys

MODELS = {
    "efficientdet_lite0": {
        "url": "https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite",
        "filename": "efficientdet_lite0.tflite",
        "description": "EfficientDet Lite0 (Recommended - Fast and accurate)"
    },
    "ssd_mobilenet_v1": {
        "url": "https://storage.googleapis.com/download.tensorflow.org/models/tflite/coco_ssd_mobilenet_v1_1.0_quant_2018_06_29.zip",
        "filename": "ssd_mobilenet_v1_1_metadata_1.tflite",
        "description": "SSD MobileNet V1 (Alternative)"
    }
}

ASSETS_DIR = "app/src/main/assets"

def download_file(url, destination):
    """Download a file from URL to destination."""
    print(f"Downloading from: {url}")
    print(f"Destination: {destination}")
    
    try:
        urllib.request.urlretrieve(url, destination)
        print(f"✓ Successfully downloaded to {destination}")
        return True
    except Exception as e:
        print(f"✗ Error downloading: {e}")
        return False

def main():
    print("=" * 60)
    print("TFLite Model Downloader for Object Detection App")
    print("=" * 60)
    print()
    
    # Check if assets directory exists
    if not os.path.exists(ASSETS_DIR):
        print(f"Creating assets directory: {ASSETS_DIR}")
        os.makedirs(ASSETS_DIR, exist_ok=True)
    
    print("Available models:")
    for i, (key, model) in enumerate(MODELS.items(), 1):
        print(f"  {i}. {key} - {model['description']}")
    print()
    
    choice = input("Enter model number to download (1-2), or 'q' to quit: ").strip()
    
    if choice.lower() == 'q':
        print("Exiting...")
        return
    
    try:
        choice_num = int(choice)
        if choice_num < 1 or choice_num > len(MODELS):
            print("Invalid choice!")
            return
        
        model_key = list(MODELS.keys())[choice_num - 1]
        model = MODELS[model_key]
        
        destination = os.path.join(ASSETS_DIR, model['filename'])
        
        if os.path.exists(destination):
            overwrite = input(f"File {destination} already exists. Overwrite? (y/n): ").strip().lower()
            if overwrite != 'y':
                print("Cancelled.")
                return
        
        print(f"\nDownloading {model['description']}...")
        success = download_file(model['url'], destination)
        
        if success:
            print(f"\n✓ Model downloaded successfully!")
            print(f"  Location: {destination}")
            print(f"\nNext steps:")
            print(f"  1. Rebuild your Android app")
            print(f"  2. Run the app and check Logcat for 'ObjectDetector' logs")
        else:
            print(f"\n✗ Download failed. Please download manually:")
            print(f"  URL: {model['url']}")
            print(f"  Save as: {destination}")
    
    except ValueError:
        print("Invalid input! Please enter a number.")
    except KeyboardInterrupt:
        print("\n\nCancelled by user.")
    except Exception as e:
        print(f"Error: {e}")

if __name__ == "__main__":
    main()
