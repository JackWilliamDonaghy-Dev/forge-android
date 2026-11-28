package dev.jackdonaghy.forge

/**
 * A design signal, NOT a physiological measurement.
 *
 * The score describes the planned movement's approximate visual energy.
 * It responds to the activity, position in the workout, and time left.
 * Nothing here reads sensors, estimates heart rate, or grades a person's effort.
 */
object VisualIntensity {
    fun score(plan: Plan, snapshot: TimerSnapshot): Int {
        if (snapshot.completed) return 5
        val step = plan.steps.getOrNull(snapshot.index) ?: return 0
        val elapsed = (step.seconds * 1000L - snapshot.remainingMs)
            .coerceIn(0L, step.seconds * 1000L)
        val progress = elapsed.toFloat() / (step.seconds * 1000f)
        val durationBefore = plan.steps.take(snapshot.index).sumOf { it.seconds }
        val journey = ((durationBefore + elapsed / 1000f) / plan.durationSeconds)
            .coerceIn(0f, 1f)

        val intensity = when (step.phase) {
            Phase.WARMUP -> 9f + 19f * progress + 3f * journey
            Phase.EXERCISE -> {
                // Later work intervals feel slightly stronger, but the movement
                // determines the majority of the colour depth.
                53f + movementLoad(step.name) * 32f + journey * 8f + progress * 4f
            }
            Phase.REST -> 43f - 26f * progress + journey * 5f
            Phase.COOLDOWN -> 23f - 16f * progress
        }
        return intensity.toInt().coerceIn(0, 100)
    }

    /**
     * Colour responds to the planned movement category, not observed effort.
     * This mapping covers the full Forge 2 exercise library without assuming
     * physical measurements or changing the workout's actual difficulty.
     */
    private val groupByMovement: Map<String, MovementGroup> = (
        ExerciseLibrary.foundation.values +
        ExerciseLibrary.build.values +
        ExerciseLibrary.challenge.values
    ).flatten().associate { it.name to it.group }

    private fun movementLoad(name: String): Float {
        if (name in setOf("Squat jumps", "Step-back burpees", "Fast feet",
                "Mountain climbers", "High knees")) return 1.0f
        return when (groupByMovement[name]) {
            MovementGroup.SQUAT -> 0.73f
            MovementGroup.HINGE -> 0.54f
            MovementGroup.PUSH -> 0.75f
            MovementGroup.UPPER_BACK -> 0.46f
            MovementGroup.SINGLE_LEG -> 0.79f
            MovementGroup.CONDITIONING -> 0.86f
            MovementGroup.CORE_BRACE -> 0.56f
            MovementGroup.CORE_SIDE -> 0.54f
            null -> 0.55f
        }
    }
}
