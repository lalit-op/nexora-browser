/* Public browser config only. Restrict any YouTube API key by HTTP referrer in Google Cloud. */
window.NEXORA_CONFIG = {
  musicApiBase: "", // Set to deployed Cloudflare Worker HTTPS URL.
  youtubeApiKey: "", // Optional: YouTube Data API v3 key for in-app search.
  googleClientId: "" // Reserved; Google sign-in is not implemented in this web companion.
};