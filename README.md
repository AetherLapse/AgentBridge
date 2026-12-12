# AgentBridge

> Formerly **ClaudiaBridge**. Renamed — it bridges an agent to the phone, not a person.

An Android app that lets a remote agent *see and drive* the device, rather than asking a human to tap things.

## Architecture

- **Screen capture** — `MediaProjection` streams the display to the server over **WebSocket**, so the far end sees
  frames rather than a verbal description of them
- **Control** — an `AccessibilityService` exposes taps, swipes and text entry, and publishes the live UI tree
  (node ids, bounds, text) so the agent can target elements instead of guessing coordinates
- **Session** — the app opens, you tap *Connect & Start Bridge*, grant the capture permission once, and the socket
  carries both directions from then on

## Status

| Item | Value |
|---|---|
| Last shipped build | `ClaudiaBridge-v1.8.apk` (3.8 MB) — **not** published, it embeds a live endpoint and token |
| Package in the binary | `com.aether.claudiabridge` → to become `com.aether.agentbridge` |
| Source | recovered from the v1.8 APK and **scrubbed**, see `NOTES.md` |

## Layout

```
src/com/aether/claudiabridge/  nine classes: service, WS client, a11y control, VPN
res/                           layouts, drawables, values
AndroidManifest.xml            decoded manifest
NOTES.md                       provenance + the exact scrub report — read this first
```

## Private data

The binary carried this project's real server address, a default auth token and 22 VPN route carve-outs that pinned
the server's exact /28–/31 neighbourhood. **All three are removed here** and replaced with placeholders
(`YOUR_SERVER_HOST`, `CHANGE_ME`, `YOUR_SERVER_IP/32`); supply them at build time. The APK is therefore kept out of
the releases — attaching it would republish exactly what the scrub removed.

## Notes

This is a personal remote-operation tool: it reads what is on the screen and performs gestures a human could
perform. It is not a surveillance tool and holds no WhatsApp or banking internals — AccessibilityService sees the
accessibility tree, nothing more.

## Build

Needs an Android SDK and JDK, neither on this host — nothing here compiles yet. Rebuild path: scaffold a Gradle
project on `com.aether.agentbridge`, port `BridgeService` and `WsClient` first (the transport is the hard part),
then `ControlService` and the VPN split-tunnel.
