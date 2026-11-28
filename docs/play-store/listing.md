# Google Play listing

Text and answers for the Play Console. Graphics are in [`graphics/`](graphics/).

## Main store listing

**App name** (30 max): `FFL Live`

**Short description** (80 max):

```
Live Yahoo Fantasy Football scores, scoring plays and home-screen widgets.
```

**Full description** (4000 max):

```
FFL Live puts your Yahoo Fantasy Football league on your phone, live: your matchup, every matchup in the league, and the NFL slate, with the play that last moved each score.

All it needs is your league id. No sign-in, no account, no ads.

• My Matchup: your team against your opponent, with the NFL games your starters are playing in.
• League: every matchup, each with the play that last moved its score. Tap one for both lineups and a win probability.
• NFL: the week's games with clock, down and distance, possession, red-zone badge and play list.
• Live projections, coloured against the morning's number.
• A player's season, week by week, with the weeks to come projected.
• Live mode (optional): keeps scores current with the app closed during games and sends alerts when your player scores, your opponent scores, or the lead changes. It starts shortly before kickoff and stops when the games are over.
• Two home-screen widgets: your matchup, and the whole league.
• Several leagues, switched from the title bar.

Points are computed from Yahoo's live stat feed with your league's own scoring settings, so they often land ahead of Yahoo's own app.

Fantasy data provided by Yahoo Fantasy. Past weeks' player stat lines and the NFL schedule come from ESPN. FFL Live is an independent app and is not affiliated with, endorsed by, or sponsored by Yahoo, ESPN or the NFL.
```

**App icon**: `graphics/icon-512.png` · **Feature graphic**: `graphics/feature-graphic-1024x500.png`
**Phone screenshots**: `graphics/1-league.png` … `graphics/4-widgets.png` (1080×1920)

**Category**: Sports · **Tags**: Fantasy sports, Football · **Contact email**: required (shown publicly)
· **Website**: https://github.com/johnbr/ffl-yahoo-android

**Privacy policy URL**: https://github.com/johnbr/ffl-yahoo-android/blob/main/docs/privacy.md

## App content

| Section | Answer |
| --- | --- |
| Privacy policy | URL above |
| Ads | No ads |
| App access | All functionality available without special access. Reviewers need a league id: give a public league's id and say "Enter this league id on the first screen; no sign-in exists." |
| Content rating (IARC) | Category: **"All Other App Types"**. Violence, sexuality, language, controlled substances: no. Gambling / simulated gambling: **no** (no wagering; the win probability is a statistic). User interaction / sharing location / digital purchases: no. Expect Everyone / PEGI 3. |
| Target audience | **18 and over** (keeps it outside the Families policy; fantasy football is an adult audience). Appeals to children: no. |
| News app | No |
| Data safety | See below |
| Government app | No |
| Financial features | None |
| Health | None |

### Data safety

- **Does your app collect or share any of the required user data types?** **No.** The app sends
  league ids to Yahoo and ESPN to fetch public scores; a league id is not one of Play's user-data
  types, and no personal or device identifier is sent. Nothing reaches the developer.
- Encrypted in transit: yes (all HTTPS). Deletion request: not applicable (no data collected).

### Foreground service (Policy → App content → Foreground service permissions)

- Type: **Special use** (`FOREGROUND_SERVICE_SPECIAL_USE`).
- Description: "Live mode, which the user turns on in Settings, keeps a fantasy football matchup's
  scores current and sends scoring alerts during NFL games while the app is closed. It starts shortly
  before kickoff (from an exact alarm the user allowed) and stops itself when the games are over. The
  user can stop it from its ongoing notification. Interrupting it would leave scores and alerts minutes
  behind the games."
- Video: Play asks for a link to a short screen recording showing the feature. Record: Settings →
  Live mode on → "Start now" → the ongoing notification → a score updating → "Stop for now".

### Exact alarms

The play flavor uses `SCHEDULE_EXACT_ALARM` (user-granted, no Console declaration). It does **not**
use `USE_EXACT_ALARM`, which Play restricts to alarm-clock and calendar apps.
