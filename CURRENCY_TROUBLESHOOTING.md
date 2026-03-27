# Currency Detection Troubleshooting Guide

## 🔍 Common Issues and Solutions

### 1. **Simulated Detection Mode Active**
The currency detector is currently in simulated mode for testing. To enable actual detection:

**Solution A: Test Simulated Mode First**
- Open the app
- Switch to Currency Mode using the toggle button
- The app should randomly announce currency denominations
- If this works, the integration is correct

**Solution B: Enable Actual Detection**
In `CurrencyDetector.kt`, change:
```kotlin
private var useSimulatedDetection = true // Change to false
```

### 2. **Camera Permission Issues**
**Check:** Ensure camera permission is granted
**Solution:** 
- Go to App Settings > Permissions > Camera
- Enable camera access

### 3. **Mode Switching Not Working**
**Check:** The currency toggle button functionality
**Solution:**
- Look for "Currency Mode" button in UI
- Button should change color when pressed
- Sensor indicator should turn blue in currency mode

### 4. **No Voice Output**
**Check:** Text-to-Speech system
**Solution:**
- Ensure device has TTS engine installed
- Check volume is not muted
- Test with regular TTS in device settings

### 5. **Debugging Steps**

#### Step 1: Check Logs
Connect device and run:
```bash
adb logcat | grep -i "currency\|mainactivity"
```

Look for these log messages:
- "Currency detector initialized successfully"
- "Currency detector is READY and listening"
- "Currency detected:" messages

#### Step 2: Test Manual Detection
Add this test method to MainActivity:

```kotlin
fun testCurrencyDetection() {
    if (isCurrencyMode && currencyDetector != null) {
        // Force a test detection
        currencyDetector?.simulateDetection("100", 0.9f)
        Log.d("Test", "Manual currency detection triggered")
    }
}
```

#### Step 3: Verify Integration Points
Check these components are working:

1. **CurrencyDetector initialization** in MainActivity.onCreate()
2. **Frame processing** in analyze() method
3. **Mode switching** in toggleCurrencyMode()
4. **TTS callback** in onCurrencyDetected()

### 6. **Quick Test Procedure**

1. **Launch app**
2. **Grant camera permission**
3. **Switch to Currency Mode** (button should turn blue)
4. **Watch logs** for initialization messages
5. **Point at any surface** (simulated detection should trigger)
6. **Listen for voice announcements**

### 7. **Expected Behavior**

✅ **Working System:**
- Blue indicator in currency mode
- Random currency announcements every 3+ seconds
- Vibration feedback on detections
- TTS voice output

❌ **Issues to Investigate:**
- No mode switching UI
- No voice output at all
- No log messages about currency detection
- App crashes when switching modes

### 8. **Emergency Debug Mode**

Add this to MainActivity for maximum debugging:

```kotlin
// Add to onCreate()
Handler(Looper.getMainLooper()).postDelayed({
    if (isCurrencyMode) {
        currencyDetector?.simulateDetection("500", 0.85f)
        Log.d("EMERGENCY", "Forced test detection")
    }
}, 5000) // Test after 5 seconds
```

## 📱 If All Else Fails

1. **Reinstall the app** completely
2. **Clear app data/cache**
3. **Check Android version** compatibility (min SDK 24)
4. **Verify device has camera** and proper permissions

The system is designed to work with simulated detection first, then actual model integration later. Start with confirming the simulated mode works, then we can enable real currency detection.