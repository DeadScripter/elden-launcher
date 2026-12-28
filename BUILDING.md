# Building Elden Launcher

## Prerequisites

- Android Studio (Ladybug or newer) with SDK 35, NDK r27+
- JDK 17

## Build

```bash
git clone https://github.com/DeadScripter/elden-launcher
cd elden-launcher
./gradlew :app:assembleDebug      # quick dev build
./gradlew :app:assembleRelease    # release (signing via env vars EL_SIGN_STORE / EL_SIGN_ALIAS / EL_SIGN_PASS)
./gradlew :app:testDebugUnitTest  # JVM unit tests
```

## Linking the game runtimes

See `app/src/main/cpp/RUNTIME_INTEGRATION.md` for how Banana Native / Daedalus `.so` files are produced and linked.
