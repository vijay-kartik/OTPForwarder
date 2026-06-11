# OTP Forwarder

A personal Android utility that forwards incoming OTP messages to another device via phone number or email.

Useful when your SIM is in one device but you need OTPs on another — the app listens for incoming SMS, detects OTPs, and forwards them automatically to the destinations you configure.

## Features

- **Automatic OTP detection** — a broadcast receiver listens for incoming SMS and detects OTP messages
- **Forward via SMS** — relay OTPs to one or more phone numbers
- **Forward via email** — deliver OTPs to email inboxes through Gmail SMTP (using a Gmail App Password, validated at setup time)
- **Destination management** — add, enable/disable, and remove phone and email destinations
- **Forwarding logs** — per-event history of what was forwarded, where, and with what outcome, including a force-retry for failed events
- **Reliable delivery** — forwarding runs through WorkManager with exponential backoff, so it survives process death and retries on failure
- **Settings** — master forwarding toggle, optional forwarding delay (0–30s), per-event notifications, and a developer mode with debug logs
- **Onboarding** — guided first-run setup with permission requests

## Privacy & security

- All processing happens on-device. There is no backend server and no analytics; message content goes only to the destinations *you* configure.
- Gmail credentials are stored in `EncryptedSharedPreferences` (AES-256-GCM), never in plain text.
- Email is sent directly from the device to Gmail's SMTP server over STARTTLS.

## Tech stack

- 100% Kotlin, Jetpack Compose + Material 3
- MVVM (contract-based state/intent per screen) with Hilt DI
- Room for destinations and logs, DataStore for preferences
- WorkManager for background forwarding
- JavaMail for SMTP, Coroutines + Flow throughout
- Min SDK 33, target SDK 35

## Architecture

Multi-module setup with convention plugins in `build-logic/`:

```
app/                  # Entry point, navigation, DI wiring
core/
  common/             # Shared utilities
  data/               # Repository implementations
  database/           # Room database (destinations, forwarding logs)
  datastore/          # DataStore-backed app settings
  designsystem/       # Theme and shared UI components
  domain/             # Repository interfaces and use cases
  model/              # Domain models
  network/            # Gmail SMTP email sender
  security/           # Encrypted credential storage
  sms/                # SMS receiving, OTP detection, forwarding worker
feature/
  onboarding/         # First-run setup and permissions
  home/               # Main screen
  destinations/       # Manage phone/email forwarding destinations
  email/              # Gmail credential setup
  logs/               # Forwarding history
  settings/           # Cross-cutting preferences
```

## Getting started

1. Clone the repo and open it in Android Studio (AGP 8.x, JDK 17+).
2. Build and install:
   ```sh
   ./gradlew :app:installDebug
   ```
3. Complete onboarding and grant SMS permissions.
4. Add a destination:
   - **Phone number** — works immediately via SMS.
   - **Email** — first set up Gmail with your address and an [App Password](https://support.google.com/accounts/answer/185833) (requires 2-Step Verification on your Google account); the app verifies the credentials before saving.
5. Done — incoming OTPs are forwarded automatically.

### Required permissions

- `RECEIVE_SMS` — to detect incoming OTPs
- `SEND_SMS` — to forward OTPs to a phone number

## Testing

```sh
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Instrumentation tests (device/emulator required)
```

## Disclaimer

Built for personal use. Forwarding OTPs reduces the security of two-factor authentication — only forward to devices and inboxes you control, and use at your own risk.
