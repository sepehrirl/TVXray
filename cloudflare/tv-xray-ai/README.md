# TVXray AI Worker

Dedicated Cloudflare Worker for the TVXray Android TV application.

## API

- `GET /health` — service health and TVXray identity.
- `POST /v1/chat` — temporary chat inference with an optional, consented Android TV diagnostic snapshot.

## Privacy and safety

- No conversation database or prompt-content logging is implemented.
- The Worker uses request data only to produce the current response.
- The client sends a minimized TV diagnostics snapshot only after explicit user consent.
- Unique build identifiers and personal data are excluded from the snapshot.
- Rate limiting is best-effort per Worker isolate; it is not a global quota.
- Never send passwords, account credentials, or other sensitive information.

## Local checks

```sh
npm install
npm test
npm run typecheck
```

## Deployment

Deploy with Wrangler from this directory. The Worker uses the Cloudflare Workers AI binding named `AI`; no model API key is stored in this repository.
