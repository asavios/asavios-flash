# Asavios Flash ⚡

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Android_8.0+-229900?logo=android&logoColor=white)](https://developer.android.com/about/versions)

**Asavios Flash** is a standalone Android tool for managing and repairing phones without root. It brings ADB and Fastboot tools straight to your phone, so you can debloat, tweak, sideload and flash devices without a computer.

It works in two modes:
1. **Local mode:** works on the phone it's installed on, using [Shizuku](https://shizuku.rikka.app/) to run system-level commands without root.
2. **OTG host mode:** connect another Android phone with a USB OTG cable and your phone becomes an ADB/Fastboot host that can debug, configure or flash it.

---

## Features

*   **Boot Manager:** reboot a phone (local or over OTG) to System, Bootloader, Fastboot or Recovery.
*   **UI Adjustments:** change animation speeds and screen density (DPI).
*   **Private DNS:** set system-wide Private DNS to Automatic, a custom hostname, or Off.
*   **Battery Optimizer & Diagnostics:** manage Adaptive Battery, Doze, app compilation, live battery readings and unplugged simulation.
*   **Debloater:** scan, disable or uninstall pre-installed apps, with safety ratings and snapshot backup/restore.
*   **APK Installer:** install single APKs and `.apkm`, `.xapk` and `.apks` bundles.
*   **Audio Mods & Bluetooth Repair:** adjust volume-warning limits, reset the Bluetooth stack and apply OEM battery exemptions.
*   **Bootloader Tools & Pixel Magisk Patcher:** guided bootloader lock/unlock, Fastboot utilities, and a 6-step Pixel `init_boot`/`boot` Magisk patching workflow.
*   **Home Assistant Installer:** set up Home Assistant Core inside Termux over ADB.

---

## Requirements

### Local mode
1. Install **Shizuku** from Google Play, F-Droid or GitHub.
2. Start Shizuku using **Wireless Debugging** in Developer Options.
3. Open **Asavios Flash** and allow access when asked.

### OTG host mode
1. Turn on **USB Debugging** on the phone you want to work on (Settings > Developer Options > USB Debugging).
2. Connect the two phones with a **USB OTG** cable or adapter.
3. Open **Asavios Flash** and allow USB access when asked.

---

## Download

Ready-to-install APKs are built automatically. Open the [Actions](https://github.com/asavios/asavios-flash/actions/workflows/build-apk.yml) tab, choose the latest successful run, and download **asavios-flash-debug-apk** from Artifacts.

## Build from source

Requires JDK 17 and the Android SDK.
```
git clone https://github.com/asavios/asavios-flash.git
cd asavios-flash
./gradlew :app:assembleDebug
```
The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

---

## Warning

Changing system settings, disabling important apps or flashing boot partitions can cause bootloops or data loss. Unlocking a bootloader erases the phone. Use this app at your own risk.

---

## Contact

*   Email: asavios.mw@gmail.com
*   Phone / WhatsApp: +265 983 174 539

---

## License & credits

Asavios Flash is licensed under the **GNU General Public License v3.0**. See [LICENSE](LICENSE).

This app is a modified version of [80bee](https://github.com/Endda/80bee-app) by Endda (GPL-3.0). Asavios Flash changes the name, design, colors, icon and contact details.

### Third-party notices
*   **[adblib](adblib/LICENSE):** based on [cgutman/AdbLib](https://github.com/cgutman/AdbLib) (Copyright (c) 2013, Cameron Gutman, BSD 3-Clause License) with USB OTG extensions by xudong.
*   **[UAD-NG](https://github.com/Universal-Debloater-Alliance/universal-android-debloater-next-generation)** and **[BloatwareHatao](https://github.com/ImKKingshuk/BloatwareHatao):** package descriptions in `app/src/main/assets/80bee_ultimate_db.json` come from these projects (GPL-3.0).
