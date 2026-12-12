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
| Last shipped build | `ClaudiaBridge-v0.3.apk` |
| Package | `com.aether.agentbridge` (was `com.claudia.bridge`) |
| State | source lost with the old build host — being restored |

v0.3 was the build where screen capture started working end to end after the permission flow was fixed.

## Notes

This is a personal remote-operation tool: it reads what is on the screen and performs gestures a human could
perform. It is not a surveillance tool and holds no WhatsApp or banking internals — AccessibilityService sees the
accessibility tree, nothing more.

## Build

Kotlin, standard Android Gradle project — `./gradlew assembleDebug`. Not yet verified on this host (no Android SDK
or build JDK installed here).
