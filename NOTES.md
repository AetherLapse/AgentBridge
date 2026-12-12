# Provenance and scrub report

Recovered from `ClaudiaBridge-v1.8.apk` (3.8 MB) with jadx 1.5.7, then **edited to remove private endpoints
before publishing**. This file records exactly what was changed, because scrubbed source is no longer a faithful
copy of the binary.

## What was in the APK

| Item | Where | Action |
|---|---|---|
| Live server endpoint `ws://<server-ip>:8765/ws` | `MainActivity.DEFAULT_URL` | replaced with `ws://YOUR_SERVER_HOST:8765/ws` |
| Default auth token `claudia-2026` | `MainActivity.DEFAULT_TOKEN` | replaced with `CHANGE_ME` |
| 22 route carve-outs pinning the server's exact `/28`–`/31` neighbourhood | `ClaudiaVpnService` route array | removed; a single `YOUR_SERVER_IP/32` placeholder remains |

The coarse route entries (`0.0.0.0/3`, `32.0.0.0/7`, `34.0.0.0/8`, `35.0.0.0/10`, `35.64.0.0/12`, `35.80.0.0/13`,
`35.88.0.0/17`, `35.88.128.0/18`, `35.88.192.0/19`, `128.0.0.0/1`) were kept: they are public AWS service CIDRs, not
addresses belonging to this project. Together they narrow traffic to an AWS region, not to a host.

**The APK itself is deliberately not attached to a release.** It still contains the original endpoint and token, so
publishing it would undo the scrub. Keep it locally.

## Recovered classes

| File | Role |
|---|---|
| `MainActivity.java` | URL + token fields, Connect & Start Bridge, VPN toggle, status polling |
| `BridgeService.java` | foreground service: WebSocket session, command dispatch, tunnel open/close |
| `WsClient.java` | the socket client and reconnect loop |
| `ControlService.java` | AccessibilityService: gestures, text entry, UI-tree reads |
| `ClaudiaVpnService.java` | VpnService split-tunnel, MTU, DNS, protected socket factory |
| `VpnProtectingSocketFactory.java` | keeps bridge traffic outside the tunnel |
| `Telemetry.java`, `CrashLog.java`, `BridgeApp.java` | metering, crash capture, app init |

`R.java` omitted (generated per build).

## Limits, same as the other recovered repos

- Original was **Kotlin**; this is decompiled Java — no local variable names, lambdas collapsed, default arguments
  expanded
- **No Gradle scaffold**, no signing key
- jadx reported 77 errors across the APK (library classes); the app's own nine classes came out clean
- Manifest: `com.aether.claudiabridge`, `versionCode 1`, `versionName 0.1`, `minSdk 26`, `targetSdk 34` — to become
  `com.aether.agentbridge` on the first real build

## Verdict

**Reference source, not a working project.** Enough to read how the bridge worked end to end and to rebuild it
faithfully, with the endpoint and token supplied at build time instead of baked in.
