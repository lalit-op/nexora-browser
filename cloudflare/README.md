# Cloudflare sync API (planned foundation)

The companion currently stores its demo bookmark list in browser localStorage. Cloud sync is deliberately not turned on until an account/device identity and security model are implemented.

Recommended zero-cost starting point:
- Cloudflare Worker for API routes.
- D1 for user-scoped bookmark/settings records.
- Optional R2 only if later syncing favicons or exported files is needed.

Never place a Cloudflare API token, database credential, or master secret in the GitHub Pages frontend or Android source. The next implementation step is authenticated per-user sync with explicit opt-in and a device pairing flow.
