# Resonance Stage 3D

Resonance Stage 3D is a native port of the Web MIDI keyboard simulator. It runs in Shared Space using Kotlin, PICO Spatial SDK 6.3.4, and SpatialUI.

## Features

- 37-key spatial keyboard spanning three octaves
- Six on-device synth presets and eight drum pads
- Master volume, tempo, two-octave transposition in either direction, and a metronome
- Local recording, playback, and JSON export
- Controller hover feedback and haptics

## Build and install

```bash
./gradlew packageSpatialDeviceTest
pico-cli app install ./app/build/outputs/apk/deviceTest/PicoSpatialMidi-3D-v1.1.2-debug.apk
pico-cli app launch io.github.picovibelab.resonancestage3d --activity com.haisnap.spatialmidi.platform.LaunchActivity
```

You can also use ADB.

```bash
adb install -r ./app/build/outputs/apk/deviceTest/PicoSpatialMidi-3D-v1.1.2-debug.apk
adb shell am start -n io.github.picovibelab.resonancestage3d/com.haisnap.spatialmidi.platform.LaunchActivity
```

The debug-signed build supports sideloading on devices and emulators. Use a release signing configuration for production distribution.
