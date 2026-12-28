# Elden Launcher testing notes

- Unit tests (JVM): `./gradlew :app:testDebugUnitTest` — covers frame-gen gating logic and CPU mask math.
- On-device smoke test: install a debug build, open Settings, toggle Frame Gen quality presets and confirm logcat lines from `EldenLauncherJNI`.
- Performance validation: measure base frame times with and without interpolation at each `GraphicsProfile`, and verify `AdaptivePacer` avoids inserting frames during load spikes (>40 ms).
