# Forge 2.0 — Full-body workout generator

Version 2.0 is a workout-engine update. The tested Forge Ambient interface stays
unchanged, apart from showing **CORE FINISHER** as the exercise section heading.

## Durations and circuit structure

| Level | Warm-up | Main circuit | Core finisher | Cooldown | Total |
| --- | --- | --- | --- | --- | --- |
| Foundation | 4 × 60 s | 5 moves × 2 rounds, each 52 s + 24 s rest | 2 moves × 2 rounds, each 46 s + 24 s rest | 3 × 60 s | **24:20** |
| Build | 4 × 60 s | 6 moves × 2 rounds, each 60 s + 25 s rest | 2 moves × 2 rounds, each 60 s + 22 s rest (last rest 24 s) | 3 × 60 s | **29:30** |
| Challenge | 4 × 60 s | 6 moves × 3 rounds, each 57 s + 15 s rest | 2 moves × 2 rounds, each 58 s + 20 s rest | 3 × 60 s | **33:48** |

Each timed rest after a section's final movement provides the transition to
the next section. No extra setup pages or exercise-selection menus are added.

## Randomization

The app selects the full set of movements exactly once when a workout is chosen,
then stores the generated plan throughout preparation and the whole workout.
All main rounds repeat **the same selections in the same order**. The final
two core exercises are randomly selected once and repeated for two rounds.

Selection is balanced by categories: squat/knee-dominant legs; hips/glutes;
upper-body push; prone upper-back activation; conditioning; and unilateral
legs in Build/Challenge. The core finisher contains one bracing exercise
and one lateral/rotational exercise. Each level has appropriate variations.

Every selected exercise has a short specific form reminder; rest steps announce
the upcoming exercise. Warm-up, cooldown and 37-second demo are stable.

## No extra complexity

The interaction is still **Foundation / Build / Challenge**. New sessions
receive new variations automatically. The current session never rerolls
between rounds. The user does not need to manage a library.

## Safety and scope

A floor mat and bodyweight suffice for most exercises. Some options require a
secure wall or incline. The prone back movements promote activation but do not
replace resisted pulling. Switch sides halfway when stated. Avoid forcing a
movement, and pause or stop when required. The visual "intensity" score is
a design approximation, not measured physical effort or medical advice.

## Checks

Unit tests validate durations across many random seeds, balanced coverage,
repeated circuit order, two-movement finisher, exercise cues, transition cues,
and deterministic seeded generation. CI must also compile the Android APK.
Phone testing is needed before merging into stable main.

## Branch

`feature/forge-v2-workout-generator` targets `main`; Android app ID remains
`dev.jackdonaghy.forge`, with versionCode 6 and versionName 2.0.0.
