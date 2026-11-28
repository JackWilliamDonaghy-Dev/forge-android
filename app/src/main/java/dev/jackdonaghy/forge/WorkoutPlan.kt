package dev.jackdonaghy.forge

import kotlin.random.Random

/** Existing timer phases. Sections provide context without adding new screens. */
enum class Phase { WARMUP, EXERCISE, REST, COOLDOWN }
enum class WorkoutSection { WARMUP, MAIN, CORE, COOLDOWN }

data class Step(
    val name: String,
    val guidance: String,
    val seconds: Int,
    val phase: Phase,
    val section: WorkoutSection = WorkoutSection.MAIN
) {
    init { require(seconds > 0) { "Every workout step must be longer than zero seconds" } }
}

data class Plan(val id: String, val name: String, val level: String, val steps: List<Step>) {
    val durationSeconds: Int get() = steps.sumOf { it.seconds }
    val durationLabel: String get() = "%d:%02d".format(durationSeconds / 60, durationSeconds % 60)
}

enum class MovementGroup {
    SQUAT, HINGE, PUSH, UPPER_BACK, SINGLE_LEG, CONDITIONING,
    CORE_BRACE, CORE_SIDE
}
data class ExerciseOption(val name: String, val cue: String, val group: MovementGroup)
private fun option(name: String, group: MovementGroup, cue: String) =
    ExerciseOption(name, cue, group)

/**
 * Equipment-light, curated movement choices. Prone back exercises provide
 * shoulder and back activation, not the resistance of rows/pull-ups.
 */
object ExerciseLibrary {
    private val squat = MovementGroup.SQUAT
    private val hinge = MovementGroup.HINGE
    private val push = MovementGroup.PUSH
    private val upperBack = MovementGroup.UPPER_BACK
    private val singleLeg = MovementGroup.SINGLE_LEG
    private val conditioning = MovementGroup.CONDITIONING
    private val brace = MovementGroup.CORE_BRACE
    private val side = MovementGroup.CORE_SIDE

    val foundation = mapOf(
        squat to listOf(
            option("Bodyweight squats", squat, "Keep heels down; let your knees follow your toes."),
            option("Tempo squats", squat, "Lower slowly and stand tall without rushing."),
            option("Half squats", squat, "Use a comfortable depth and keep your feet planted.")
        ),
        hinge to listOf(
            option("Glute bridges", hinge, "Press through heels; avoid arching your lower back."),
            option("Bodyweight good mornings", hinge, "Hinge at the hips with a neutral spine."),
            option("Hip hinge reaches", hinge, "Push hips back; reach forward without rounding.")
        ),
        push to listOf(
            option("Wall push-ups", push, "Keep your body straight, with elbows angled back."),
            option("Knee push-ups", push, "Make a straight line from knees to shoulders."),
            option("Incline push-ups", push, "Use a secure surface; avoid letting your hips sag.")
        ),
        upperBack to listOf(
            option("Prone W raises", upperBack, "Squeeze shoulder blades down; avoid lifting your chin."),
            option("Reverse snow angels", upperBack, "Move arms slowly and keep your neck relaxed."),
            option("Prone Y raises", upperBack, "Lift gently without shrugging your shoulders.")
        ),
        conditioning to listOf(
            option("Marching high knees", conditioning, "Stand tall and move at a controllable rhythm."),
            option("Step-out jacks", conditioning, "Step wide one foot at a time; land softly."),
            option("Alternating knee drives", conditioning, "Keep your trunk upright as your knee rises.")
        ),
        brace to listOf(
            option("Dead bugs", brace, "Keep your lower back steady as opposite limbs extend."),
            option("Bird dogs", brace, "Reach long without twisting your hips."),
            option("Forearm plank on knees", brace, "Brace gently and keep hips in line with your shoulders.")
        ),
        side to listOf(
            option("Side plank on knees", side, "Switch sides halfway; keep hips lifted."),
            option("Standing cross-body crunch", side, "Rotate slowly instead of swinging your arms."),
            option("Standing knee-to-elbow", side, "Alternate sides and keep your balance.")
        )
    )
    val build = mapOf(
        squat to listOf(
            option("Tempo squats", squat, "Control the lowering and keep your heels grounded."),
            option("Squat pulses", squat, "Keep knees aligned; don't bounce into the joints."),
            option("Pause squats", squat, "Pause briefly at a comfortable depth.")
        ),
        hinge to listOf(
            option("Glute bridge march", hinge, "Keep the hips level as you lift each foot."),
            option("Single-leg glute bridge", hinge, "Switch legs halfway; avoid twisting your pelvis."),
            option("Bodyweight good mornings", hinge, "Hinge at the hips, not by rounding your back.")
        ),
        push to listOf(
            option("Push-ups", push, "Brace your trunk and avoid flaring elbows wide."),
            option("Close-hand push-ups", push, "Keep elbows tucked; switch to knees if needed."),
            option("Incline push-ups", push, "Use a stable support and keep your body straight.")
        ),
        upperBack to listOf(
            option("Prone W squeezes", upperBack, "Draw elbows toward your ribs without lifting your chin."),
            option("Reverse snow angels", upperBack, "Sweep arms without shrugging or straining your neck."),
            option("Prone swimmers", upperBack, "Move smoothly and keep your lower back relaxed.")
        ),
        singleLeg to listOf(
            option("Reverse lunges", singleLeg, "Step back far enough to stay balanced."),
            option("Alternating lunges", singleLeg, "Keep your front knee tracking over your foot."),
            option("Split squats", singleLeg, "Switch legs halfway; lower with control.")
        ),
        conditioning to listOf(
            option("Mountain climbers", conditioning, "Keep shoulders over hands; don't lift your hips high."),
            option("High knees", conditioning, "Move quickly only while posture remains upright."),
            option("Step-out jacks", conditioning, "Keep steps rhythmic and land lightly.")
        ),
        brace to listOf(
            option("Dead bugs", brace, "Move slowly; don't let your lower back arch."),
            option("Forearm plank", brace, "Keep a straight line from shoulders to heels."),
            option("Plank shoulder taps", brace, "Keep hips steady; widen feet for balance.")
        ),
        side to listOf(
            option("Side plank", side, "Switch sides halfway; stack hips and breathe."),
            option("Bicycle crunches", side, "Rotate through your trunk, not just your elbows."),
            option("Cross-body mountain climbers", side, "Bring knee across gently without rocking your hips.")
        )
    )
    val challenge = mapOf(
        squat to listOf(
            option("Squat jumps", squat, "Land quietly with bent knees; regular squats are a safe swap."),
            option("Squat-to-calf-raise", squat, "Drive up strongly; stay balanced at the top."),
            option("Fast tempo squats", squat, "Keep heels grounded and never sacrifice depth for speed.")
        ),
        hinge to listOf(
            option("Single-leg glute bridge", hinge, "Switch halfway; keep both hip bones level."),
            option("Glute bridge march", hinge, "Keep hips lifted as legs alternate."),
            option("Hip hinge pulses", hinge, "Keep spine long and move from the hips.")
        ),
        push to listOf(
            option("Push-ups", push, "Keep your body straight; adjust to an incline if form fades."),
            option("Tempo push-ups", push, "Lower under control; keep elbows from flaring wide."),
            option("Pike push-ups", push, "Bend elbows back; avoid collapsing through your neck.")
        ),
        upperBack to listOf(
            option("Prone swimmers", upperBack, "Use smooth shoulder motion without straining your neck."),
            option("Prone W-to-Y raises", upperBack, "Keep ribs down; don't shrug your shoulders."),
            option("Reverse snow angels", upperBack, "Sweep slowly; avoid lifting your chin.")
        ),
        singleLeg to listOf(
            option("Alternating reverse lunges", singleLeg, "Keep your torso tall and land steadily."),
            option("Split squat pulses", singleLeg, "Switch legs halfway and control the bottom position."),
            option("Alternating lateral lunges", singleLeg, "Keep the working heel down; sit hips back.")
        ),
        conditioning to listOf(
            option("Fast feet", conditioning, "Take small, quick steps without locking your knees."),
            option("Step-back burpees", conditioning, "Step to plank; brace your trunk before standing."),
            option("Mountain climbers", conditioning, "Keep shoulders stable as your legs move quickly.")
        ),
        brace to listOf(
            option("Hollow-body hold", brace, "Keep your lower back gently pressed down; bend knees if needed."),
            option("Plank shoulder taps", brace, "Keep your hips square rather than swaying."),
            option("Forearm plank", brace, "Brace evenly; don't let hips sink.")
        ),
        side to listOf(
            option("Side plank hip lifts", side, "Switch sides halfway; lower hips slowly."),
            option("Bicycle crunches", side, "Rotate from your upper body without pulling your neck."),
            option("Cross-body mountain climbers", side, "Bring knees across without twisting your whole torso.")
        )
    )

    fun catalog(id: String): Map<MovementGroup, List<ExerciseOption>> = when (id) {
        "foundation" -> foundation
        "build" -> build
        "challenge" -> challenge
        else -> error("Unknown workout level: $id")
    }
}

/**
 * The selected stations are locked when preparation begins.
 * Main rounds repeat exactly the same names and order. The two selected core
 * movements likewise repeat in the second finisher round.
 */
object Plans {
    private val warmup = listOf(
        Step("March and breathe", "Start easy and breathe steadily.", 60, Phase.WARMUP, WorkoutSection.WARMUP),
        Step("Arm circles", "Relax shoulders; rotate both directions.", 60, Phase.WARMUP, WorkoutSection.WARMUP),
        Step("Hip hinges", "Keep your back neutral as hips move behind you.", 60, Phase.WARMUP, WorkoutSection.WARMUP),
        Step("Easy squats", "Use a gentle, comfortable depth.", 60, Phase.WARMUP, WorkoutSection.WARMUP)
    )
    private val cooldown = listOf(
        Step("Slow march", "Let your breathing settle gradually.", 60, Phase.COOLDOWN, WorkoutSection.COOLDOWN),
        Step("Standing quad stretch", "Change legs halfway. Don't force the stretch.", 60, Phase.COOLDOWN, WorkoutSection.COOLDOWN),
        Step("Calf stretch and breathe", "Change sides halfway and breathe slowly.", 60, Phase.COOLDOWN, WorkoutSection.COOLDOWN)
    )

    data class Prescription(
        val id: String, val name: String, val level: String,
        val mainGroups: List<MovementGroup>, val mainRounds: Int,
        val mainWork: Int, val mainRest: Int,
        val coreWork: Int, val coreRest: Int, val finalCoreRest: Int = coreRest
    )

    private val foundation = Prescription(
        "foundation", "Foundation", "Controlled and steady",
        listOf(MovementGroup.SQUAT, MovementGroup.HINGE, MovementGroup.PUSH,
            MovementGroup.UPPER_BACK, MovementGroup.CONDITIONING),
        mainRounds = 2, mainWork = 52, mainRest = 24,
        coreWork = 46, coreRest = 24
    )
    private val build = Prescription(
        "build", "Build", "Balanced muscular endurance",
        listOf(MovementGroup.SQUAT, MovementGroup.HINGE, MovementGroup.PUSH,
            MovementGroup.UPPER_BACK, MovementGroup.SINGLE_LEG, MovementGroup.CONDITIONING),
        mainRounds = 2, mainWork = 60, mainRest = 25,
        coreWork = 60, coreRest = 22, finalCoreRest = 24
    )
    private val challenge = Prescription(
        "challenge", "Challenge", "Demanding full-body endurance",
        listOf(MovementGroup.SQUAT, MovementGroup.HINGE, MovementGroup.PUSH,
            MovementGroup.UPPER_BACK, MovementGroup.SINGLE_LEG, MovementGroup.CONDITIONING),
        mainRounds = 3, mainWork = 57, mainRest = 15,
        coreWork = 58, coreRest = 20
    )

    val prescriptions: List<Prescription> = listOf(foundation, build, challenge)

    /** Preview plans display fixed durations on the home screen. */
    val all: List<Plan> = prescriptions.mapIndexed { index, prescription ->
        generate(prescription.id, Random(4200 + index))
    }

    fun generate(id: String, random: Random = Random.Default): Plan {
        val spec = prescriptions.firstOrNull { it.id == id }
            ?: throw IllegalArgumentException("Unknown workout: $id")
        val catalog = ExerciseLibrary.catalog(id)
        val selectedMain = spec.mainGroups.map { group ->
            catalog.getValue(group).random(random)
        }
        val selectedCore = listOf(MovementGroup.CORE_BRACE, MovementGroup.CORE_SIDE).map { group ->
            catalog.getValue(group).random(random)
        }
        val steps = mutableListOf<Step>()
        steps.addAll(warmup)
        repeat(spec.mainRounds) { round ->
            selectedMain.forEachIndexed { i, exercise ->
                steps += Step(exercise.name, exercise.cue, spec.mainWork,
                    Phase.EXERCISE, WorkoutSection.MAIN)
                val next = when {
                    i < selectedMain.lastIndex -> selectedMain[i + 1].name
                    round < spec.mainRounds - 1 -> selectedMain.first().name
                    else -> "the core finisher"
                }
                steps += Step("Rest", "Next: $next.", spec.mainRest, Phase.REST, WorkoutSection.MAIN)
            }
        }
        repeat(2) { round ->
            selectedCore.forEachIndexed { i, exercise ->
                steps += Step(exercise.name, exercise.cue, spec.coreWork,
                    Phase.EXERCISE, WorkoutSection.CORE)
                val next = when {
                    i == 0 -> selectedCore[1].name
                    round == 0 -> selectedCore[0].name
                    else -> "the cooldown"
                }
                val rest = if (round == 1 && i == 1) spec.finalCoreRest else spec.coreRest
                steps += Step("Rest", "Next: $next.", rest, Phase.REST, WorkoutSection.CORE)
            }
        }
        steps.addAll(cooldown)
        return Plan(spec.id, spec.name, spec.level, steps)
    }
}
