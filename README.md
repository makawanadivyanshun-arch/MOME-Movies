# MOME

<p align="center"><img width="120" height="120" alt="247709" src="https://github.com/user-attachments/assets/a3806d60-ffe9-4a04-9176-34a437b40563" />

</p>

<p align="center">
  <strong>A modern, native Android media streaming &amp; catalog app built with Kotlin and Jetpack Compose.</strong>
</p>

 <p align="center">
  <a href="https://mome-movies.vercel.app/">
    <img src="https://img.shields.io/badge/Download-MOME-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Download MOME" />
  </a>
   
<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Platform Android" />
  <img src="https://img.shields.io/badge/Version-1.0.0%20(2009)-111111?style=flat-square" alt="Version 1.0.3" />
  <img src="https://img.shields.io/badge/Min%20SDK-24-blue?style=flat-square" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/License-MIT-brightgreen?style=flat-square" alt="MIT License" />
</p>

---

## Screenshots

| Profile system| Home | Show Details | Series with episodes |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/profile.jpg" width="300" alt="MOME Home Dark Mode" /> | <img src="screenshots/mome.jpg" width="300" alt="MOME Movie Details" /> | <img src="screenshots/show.jpg" width="300" alt="MOME Choose Source Drawer" /> | <img src="screenshots/series.jpg" width="300" alt="MOME Settings Light Mode" /> |

---
| Anime Home| 4k Streaming | Browse as catagory | Support MOME |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/anime.jpg" width="100" alt="MOME Home Dark Mode" /> | <img src="screenshots/4k.jpg" width="100" alt="MOME Movie Details" /> | <img src="screenshots/catagory.jpg" width="100" alt="MOME Choose Source Drawer" /> | <img src="screenshots/support.jpg" width="100" alt="MOME Settings Light Mode" /> |

---
## Features

- **Dark & Light Mode Switcher** — Seamlessly toggle between Dark Mode, AMOLED Pure Black, and Light Mode from Settings or the navigation drawer.
- **Dynamic Edge-to-Edge UI** — Built with Jetpack Compose and Material Design 3, featuring adaptive ambient artwork palettes, frosted glass navigation chrome, and smooth transitions.
- **Modular Source & Provider Manager** — Switch sources directly from the **Choose source** drawer and jump straight into Provider Manager via **`+ Add new source`** to install, manage, or test catalog providers.
- **Native Playback Engine** — Powered by AndroidX Media3 (ExoPlayer) with FFmpeg software audio/video decoding, HLS & DASH support, customizable subtitles, aspect ratios, playback speed, and Picture-in-Picture mode.
- **Google Cast Integration** — Stream directly to Cast-enabled TVs and speakers with a built-in mini cast bar and expanded playback controller.
- **Watchlist, Continue Watching & Downloads** — Resume where you left off across providers or local files, bookmark favorite titles, and save media for offline viewing.
- **Clean, Pop-up-Free Experience** — Zero intrusive startup or update pop-ups.

---

## App Information

| Property | Value |
| :--- | :--- |
| **App Name** | MOME |
| **Package Name** | `com.mome.tpxstudio` |
| **Version Name** | `1.0.0` |
| **Version Code** | `2009` |
| **Min SDK** | Android 7.0 (API 24) |
| **Target / Compile SDK** | Android 15 (API 35) |
| **Language & UI** | Kotlin, Jetpack Compose, Material 3 |

---

## Tech Stack

- **UI**: Jetpack Compose, Material 3, Coil (`coil-compose`)
- **Media & Streaming**: AndroidX Media3 (ExoPlayer, HLS, DASH, MediaSession, UI), Jellyfin Media3 FFmpeg Decoder, NanoHTTPD, libtorrent4j
- **Casting**: Google Cast Framework (`play-services-cast-framework`), AndroidX MediaRouter
- **Networking & Background**: OkHttp, Kotlin Coroutines & Flow, AndroidX WorkManager

---

## Building from Source

### Prerequisites
- JDK 17
- Android SDK (API 35)
- Gradle 8.x (or Android Studio Ladybug+)

### Build Debug APK
```bash
git clone <your-repository-url>
cd mome
./gradlew assembleDebug
```

The generated APK will be located at:
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## Project Structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/
│       ├── java/dev/mome/nativeapp/
│       │   ├── backend/        # Provider runtime, repositories, torrent & downloads
│       │   └── ui/             # Compose screens, theme, player, cast & components
│       └── res/                # Drawables, adaptive launcher icon, typography & strings
├── screenshots/                # App UI screenshots referenced in README.md
├── LICENSE                     # MIT License
└── README.md
```

---

## License

This project is open source and licensed under the **MIT License**. Anyone is free to copy, use, modify, merge, publish, distribute, sublicense, and/or sell copies of this code.

See the [LICENSE](LICENSE) file for the full license text.
