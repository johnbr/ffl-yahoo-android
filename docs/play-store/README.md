# Publishing to Google Play

The app has two build flavors:

| Flavor | Built by | Updates | Exact alarms |
| --- | --- | --- | --- |
| `github` | `assembleGithubRelease` → `ffl-live-vX.Y.Z.apk` on each GitHub release | itself, from GitHub releases | `USE_EXACT_ALARM` |
| `play` | `bundlePlayRelease` → `ffl-live-vX.Y.Z-play.aab` on each GitHub release | Google Play | `SCHEDULE_EXACT_ALARM` |

Play forbids an app updating itself outside Play and restricts `USE_EXACT_ALARM`, so the play flavor
drops the in-app updater (and `REQUEST_INSTALL_PACKAGES`) and asks for alarms the other way.
Settings → Live mode already prompts for "Alarms & reminders" when it is not granted.

## One-time setup

1. **Developer account**: https://play.google.com/console/signup — personal account, US$25 once,
   government ID verification, and a verified phone and contact email.
2. **Create app**: name `FFL Live`, default language English (US), App, Free.
3. **Signing**: enrol in Play App Signing. The release workflow signs the bundle with the existing
   release keystore, so that key becomes the **upload key**. For the app signing key, choose either:
   - *Google-generated* (simplest). Play installs and GitHub APKs then have different signatures,
     so switching between them means uninstalling first.
   - *Use the existing key* (export it with Play's PEPK tool when the Console offers it). Both
     builds share a signature and a user can move between them without uninstalling. This cannot be
     changed later.
4. **Store listing and App content**: fill in from [`listing.md`](listing.md).
5. **Closed testing first**: a new personal account must run a closed test with at least 12 testers
   opted in for 14 consecutive days before it can apply for production. Create a closed track, add the
   testers' Google account emails (or a Google Group), upload the `.aab`, and send them the opt-in link.
6. After the 14 days: Dashboard → **Apply for production**, then promote the release.

## Each release

release-please's release attaches `ffl-live-vX.Y.Z-play.aab`. Upload it to the track in the Console
(Test and release → the track → Create new release). The versionCode comes from the version, so
each release's is higher than the last.
