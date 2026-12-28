# Elden Launcher

<p align="center"><img src="https://img.shields.io/badge/platform-Android%2013%2B-green" alt="Android 13+"/></p>

**Elden Launcher** is a modern, high-performance Android launcher/runtime for playing **Elden Ring** from your own dumps — supporting both the **Nintendo Switch 2 (Tarnished Edition)** and **PlayStation 4** editions in a single app.

It is a ground-up remake of [Elden Native](https://github.com/0xm3trix/elden-native) with a redesigned UI, deeper performance tooling, broader CPU compatibility, frame generation, and improved graphics pipelines.

> ⚠️ **The launcher ships no game files. You must provide your own copy of the game.**

---

## Why a remake

| Area | Elden Native | Elden Launcher |
|---|---|---|
| UI | Legacy Java views, sideways tile row | Modern **Jetpack Compose**, Material 3, adaptive wide/narrow panes, theme engine |
| CPU compatibility | Single launch profile | Per-device **CPU core governor** (big/mid/little pinning, big-core affinity, per-cluster governor hints) — broadens ARM64 device support incl. without RCpc quirks |
| Frame generation | LSFG present, minimal tuning | **Frame Gen v2**: LSFG-style motion-compensated interpolation with adaptive pacing, quality presets (Off / Quality / Balanced / Performance / Ultra), auto-disable on dropped-frame detection |
| Graphics | Fixed presets | **Graphics profiles** (Fidelity / Balanced / Performance / Battery), dynamic resolution scaling with GPU-load feedback, anisotropic filtering tiers, Mali GPU bridge integration |
| Optimization | Manual | **Auto-tune**: benchmark quick-run at first launch picks a profile per device |

## Supported editions

| Edition | Status | Format |
|---|---|---|
| Nintendo Switch 2 (Tarnished Ed., v1.0.1, Title ID `0400F5802371E000`) | Supported | `.nup` |
| PlayStation 4 (v1.00 / 1.17; `CUSA18581`, `CUSA18723`, `CUSA28527`, `CUSA28863`) | Experimental | `.pkg` or extracted folder |

## Requirements

- Android 13+ · 64-bit ARM (big.LITTLE or full big-core)
- Storage for your game dump + preparation + shader cache
- PS4 path: ARM64 CPU with RCpc support, 4 KB pages

## Build

```bash
git clone https://github.com/DeadScripter/elden-launcher
cd elden-launcher
./gradlew :app:assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk` (unsigned unless signing env vars are set: `EL_SIGN_STORE`, `EL_SIGN_ALIAS`, `EL_SIGN_PASS`).

Debug build:

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

## Project layout

```
app/src/main/java/dev/elden/launcher/
├── MainActivity.kt          # Compose entry, adaptive single/dual-pane navigation
├── ui/                      # Compose screens: Home, GameDetail, Settings
├── settings/                # FrameGeneration, GraphicsProfile, CpuTuning models + logic
├── engine/                  # FrameGen controller, DRS governor, CpuGovernor, RuntimeBridge
└── runtime/                 # Switch2Runtime (Banana Native) / Ps4Runtime (Daedalus) adapters
app/src/main/cpp/            # JNI glue (framegen_native) + integration notes for upstream runtimes
app/src/test/                # Unit tests for settings logic, governor, pacing
```

## Runtime integration (important)

The gameplay runtimes themselves are large upstream projects. This repository ships the launcher, its tuning/graphics engine layer, and JNI stubs, and integrates the runtimes per `app/src/main/cpp/RUNTIME_INTEGRATION.md`:

- **Banana Native** (Switch 2 runtime) — https://git.eden-emu.dev/Wick3dPhant0m/BananaNative
- **Daedalus** (PS4 runtime) — https://github.com/erickmendes22/Elden-Ring-Daedalus-Android
- **MaliBridge** (optional Arm GPU Vulkan layer, GPL-3.0) — https://github.com/ASEbrahim/MaliBridge

## License

MIT for this launcher code. Upstream runtimes keep their own licenses — see NOTICE above and each project.
