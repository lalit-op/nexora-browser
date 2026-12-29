# Nexora music search service

From this directory run:
```sh
npx wrangler login
npx wrangler secret put YOUTUBE_API_KEY
npx wrangler deploy
```
Enable YouTube Data API v3 in Google Cloud first. Restrict the key to that API. Never commit the key. Copy the deployed HTTPS Worker URL into musicApiBase in web/config.js and commit it. Test /health and /search?q=music. Guest search needs no Google user login. The Worker rate limits per IP; CORS is not authentication and public endpoints can still consume quota. Configure Google quota limits and monitor usage. Playback remains the visible official YouTube embed; audio extraction and account sync are not implemented. Google sign-in remains unconfigured.
