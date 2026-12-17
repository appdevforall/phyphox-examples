# phyphox: Galaxy Watch sensors

Two parts:

- **`watch-app/`** - "Watch HR", a Wear OS app that serves the watch's sensors
  over Bluetooth LE:
  - heart rate as a standard heart rate sensor (Heart Rate Service, 0x180D);
  - acceleration on a custom service, `90a67d1a-24db-4cfe-b0d8-e1c50d2bcc5c`. Each
    notification on characteristic `90a67d1b-...` is 16 bytes: four float32
    little-endian values, t (seconds, from the watch's sensor clock), then x, y, z
    in m/s², gravity included.
- **`watch-heart-rate.phyphox`** - phyphox experiment: heart rate value and graph.
- **`watch-acceleration.phyphox`** - phyphox experiment: x, y and z graphs.

## Build and install the watch app

Needs JDK 21 and the Android SDK (set `ANDROID_HOME`, or `sdk.dir` in
`watch-app/local.properties`).

```bash
cd watch-app
./gradlew assembleDebug
```

The APK is `watch-app/app/build/outputs/apk/debug/app-debug.apk`. To install it,
turn on the watch's developer options (Settings > About watch > Software, tap
"Software version" seven times), then Developer options > ADB debugging and
Wireless debugging. Pair and install from a computer on the same Wi-Fi:

```bash
adb pair <watch-ip>:<pairing-port>     # code shown on the watch
adb connect <watch-ip>:<port>
adb -s <watch-ip>:<port> install watch-app/app/build/outputs/apk/debug/app-debug.apk
```

## Use

1. On the watch, open **Watch HR**, tap **Start** and allow the sensor and
   nearby-devices permissions. It shows the rate and "Waiting for phyphox".
2. Copy one of the `.phyphox` files to the phone and open it with phyphox.
3. Press start in phyphox and pick the watch in the Bluetooth device list.
   The watch shows "Sending to phyphox" and "1 connected".

## Limits

- **Keep the Watch HR screen open.** The app keeps the screen on, but stops when
  you leave it; there's no background service.
- **Heart rate: about one reading a second.** The watch's sensor updates no
  faster than that.
- **Acceleration: sampled at 50 Hz, and some samples may be dropped.** Android
  sends one notification at a time per connection; when the Bluetooth link is
  slower than the sensor, the newest sample replaces the waiting one. Each sample
  carries the watch's own time, so the graph stays correct, just sparser.
- **Acceleration time starts when phyphox connects,** not when you press start,
  so a recording can begin at a few seconds in.
- **Single-byte rates only.** The experiment reads the 8-bit rate format, which
  the watch app always sends. A chest strap that sends 16-bit rates would be misread.
- **phyphox doesn't reconnect.** If Watch HR stops or restarts mid-recording,
  pausing and restarting phyphox isn't enough: leave the experiment and reopen
  it, then pick the watch again.

## Tested

On 2026-12-17 with a Galaxy Watch6 (SM-R945U, Wear OS 6 / Android 16) and a
Pixel 6 Pro running phyphox 1.3.1-alpha1 from the Play Store: phyphox found
the watch and recorded heart rate about once a second and acceleration with the
sensor at 50 Hz (how many samples reached phyphox was not measured); the watch
showed "Sending to phyphox, 1 connected".
