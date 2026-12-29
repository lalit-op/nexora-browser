# Nexora Browser

A lightweight Android WebView browser with a GitHub Pages companion and an optional Cloudflare sync service.

## Project layout
- `web/`: static companion dashboard (GitHub Pages).
- `android/`: native Android app (Kotlin + WebView; Android 8 / API 26 baseline).
- `cloudflare/`: Workers + D1 sync API starter.
- `.github/workflows/pages.yml`: deploys the companion to GitHub Pages.

## Current status
This is the initial project foundation. The web companion is a dashboard for managing locally stored companion data; it does not remotely control Android tabs or render websites. The Android app uses Android System WebView for browsing.

## Publish the web companion
1. In GitHub, open **Settings → Pages**.
2. Set the source to **GitHub Actions**.
3. Pushes to `main` deploy the `web/` directory automatically.

## Android build
Open `android/` in Android Studio (Giraffe or newer), allow Gradle sync, then run the app on an Android 8+ device. The Android app is intentionally separate from the static web companion.

## Cloudflare sync
See [cloudflare/README.md](cloudflare/README.md). Sync is optional and is not enabled by default. Do not put secrets in the web companion.


## Nexora Music web companion

The web directory now includes a responsive music-player interface with YouTube embedded playback, local favourites/library, recent-play tracking, and a mobile-friendly mini-player. Paste a YouTube video URL or 11-character video ID into the search bar to play it. Text searches open YouTube Music search results; in-app catalogue search is not wired up yet.

Playback uses YouTube's official IFrame Player API. It does not extract audio, bypass restrictions, or provide access to a private YouTube Music library. Some videos may disallow embedding or require the user to sign in to YouTube.

Sign-in is a visible but intentionally inactive setup step. A real account system requires an OAuth client ID and a trusted auth backend/session provider. Do not collect Google passwords or place private secrets in `web/config.js`. No sign-in provider is configured in this commit.
