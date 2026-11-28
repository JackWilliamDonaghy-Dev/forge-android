package dev.jackdonaghy.forge

import org.junit.Assert.*
import org.junit.Test
import kotlin.random.Random

class CoachingPromptsTest {
    @Test fun exerciseIntroductionsContainChosenNameAndSpecificTechniqueCue() {
        Plans.prescriptions.forEach { preset ->
            val plan = Plans.generate(preset.id, Random(22))
            plan.steps.filter { it.phase == Phase.EXERCISE }.forEach { exercise ->
                assertEquals(
                    "${exercise.name}. ${exercise.guidance}",
                    CoachingPrompts.start(exercise)
                )
                assertFalse(CoachingPrompts.start(exercise).contains("Round"))
            }
        }
    }

    @Test fun restsPreviewWhicheverExerciseWasActuallySelected() {
        Plans.prescriptions.forEach { preset ->
            val plan = Plans.generate(preset.id, Random(33))
            val firstRestIndex = plan.steps.indexOfFirst { it.phase == Phase.REST }
            val rest = plan.steps[firstRestIndex]
            val following = plan.steps[firstRestIndex + 1]
            assertEquals("Next: ${following.name}.", rest.guidance)
            assertEquals("Rest. ${rest.guidance}", CoachingPrompts.start(rest))
        }
    }

    @Test fun lastMainRestAnnouncesCoreFinisher() {
        Plans.prescriptions.forEach { preset ->
            val plan = Plans.generate(preset.id, Random(1))
            val transition = plan.steps.last {
                it.section == WorkoutSection.MAIN && it.phase == Phase.REST
            }
            assertEquals("Next: the core finisher.", transition.guidance)
            assertEquals("Rest. Next: the core finisher.", CoachingPrompts.start(transition))
        }
    }

    @Test fun lastFinisherRestPreviewsCooldown() {
        Plans.prescriptions.forEach { preset ->
            val plan = Plans.generate(preset.id, Random(2))
            val transition = plan.steps.last {
                it.section == WorkoutSection.CORE && it.phase == Phase.REST
            }
            assertEquals("Next: the cooldown.", transition.guidance)
            assertEquals("Rest. Next: the cooldown.", CoachingPrompts.start(transition))
        }
    }
}
