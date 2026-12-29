# Nexora Browser

A lightweight Android WebView browser with a GitHub Pages music companion and an optional Cloudflare sync service.

## Project layout
- `web/`: static music companion (GitHub Pages).
- `android/`: native Android app (Kotlin + WebView; Android 8 / API 26 baseline).
- `cloudflare/`: Workers + D1 sync API starter.
- `.github/workflows/pages.yml`: deploys the companion to GitHub Pages.

## Publish the web companion
1. Open **Settings → Pages** in the repository.
2. Set the source to **GitHub Actions**.
3. Pushes to `main` deploy the `web/` directory automatically.

## Music companion features
- Responsive, mobile-first player UI.
- YouTube embedded playback for videos that allow embedding.
- Optional in-app search using the YouTube Data API v3.
- Local liked songs, library and queue (stored in this browser).
- Previous/next, repeat-current-track behavior, shuffle queue selection.
- Media Session metadata and play/pause/seek/track actions where supported by the browser.
- Lyrics search shortcut.
- No sign-in required to browse or play embedded videos.

## Enable in-app search
1. Create a Google Cloud project and enable **YouTube Data API v3**.
2. Create an API key and restrict it to the exact GitHub Pages website referrer, plus the API restriction for YouTube Data API v3.
3. Put the restricted key in `web/config.js` as `youtubeApiKey`.
4. Commit and deploy. If no key is configured, the app still opens YouTube Music search and accepts pasted YouTube links.

The key is visible to visitors because this is a static website. Referrer/API restrictions are essential; never put OAuth client secrets or private credentials in this file.

## Important playback limitation
This companion uses YouTube's official IFrame Player API. It plays YouTube videos inside the player; it does **not** extract audio streams or turn YouTube videos into direct MP3/audio playback. Some videos disallow embedding or require YouTube sign-in. Mobile background playback depends on Android browser and YouTube player behavior and is not guaranteed to match a native music app.

A static GitHub Pages site cannot run a private backend. Google sign-in, cross-device sync, and a true native-grade music service need a separately deployed trusted backend and provider setup. The sign-in button is intentionally a setup placeholder and does not collect passwords.

## Android build
Open `android/` in Android Studio, allow Gradle sync, then run on an Android 8+ device.
