# Forge Fitness — Version 2.0 (Review build)

**Forge 2.0** introduces randomized, full-body workout plans while retaining
the user-tested **Forge Ambient** interface and all current controls.

## Three workout choices
- **Foundation — 24:20**: five main full-body movements, two repeated rounds.
- **Build — 29:30**: six main movements, two repeated rounds.
- **Challenge — 33:48**: six main movements, three repeated rounds.

A session begins with four warm-up minutes, follows with repeated full-body
circuits and ends with a **two-round core finisher** (two distinct exercises
repeated in the same order), followed by a three-minute cooldown.

## How randomness works
The app chooses one exercise per movement category when a workout is selected.
It locks those selections before the preparation sequence, so exercises never
change within a session. The next session makes a new selection; occasional
coincidental repeats are normal. No user-facing controls are added.

Main categories cover knee-dominant legs, hip/glutes, upper pushing, prone
upper-back activation, cardio/conditioning, and, for Build/Challenge, unilateral
legs. The finisher pairs core bracing with lateral/rotational core work.

## Existing experience preserved
- Four colour themes and Still/Gentle/Alive ambient breathing modes.
- Stable centre timer, accessible pause and swipe controls.
- Total-time progress bar, next-movement voice cues, specific form tips.
- Tap-through water, clothing and mat preparation screens.
- Local session stats and optional coaching/beeps.
- A 37-second interface demo which does not count as a completed workout.

## Safety and limits
These are bodyweight and equipment-light sessions. Use stable surfaces for
incline or wall push-ups; switch sides halfway where indicated. Prone upper-
back movements are activation, not a substitute for loaded pulling exercises.
Reduce difficulty, pause or stop if needed; built-in intensity is a visual
design signal, **not** a physiological measurement.

## Release workflow
This build uses `versionName=2.0.0`, `versionCode=6`, and retains app ID
`dev.jackdonaghy.forge`. Keep it on the `feature/forge-v2-workout-generator`
branch until tested and explicitly approved for merging.

Debug APK signing may change between GitHub Actions runners, so installing
over a different debug build may fail. Uninstalling an earlier Forge build
removes its local stats and settings. Stable protected release signing is
required for seamless long-term updates.

See [docs/FORGE_2.0.md](docs/FORGE_2.0.md) and
[docs/APP_PLAYBOOK.md](docs/APP_PLAYBOOK.md) for implementation and design details.
