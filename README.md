# You Down Lite — Android starter project

This is a small native Android (Kotlin) starter app with:
- Arabic / English language toggle
- Manual URL entry
- Android Share intent receiver for shared text
- Android DownloadManager for direct HTTP(S) media URLs

## Important limitation
The app deliberately does **not** extract streams from YouTube, bypass YouTube restrictions, or download YouTube watch-page URLs. It supports direct media URLs only when you own the content or have permission to save it. For YouTube videos, use YouTube's official download options where available, or the creator's authorized original-file link.

## Build
1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Let Gradle sync.
4. Choose Build > Build Bundle(s) / APK(s) > Build APK(s).

The APK will be generated under `app/build/outputs/apk/debug/`.

Package: `com.youdownlite.app`
Minimum Android: 6.0 (API 23)
