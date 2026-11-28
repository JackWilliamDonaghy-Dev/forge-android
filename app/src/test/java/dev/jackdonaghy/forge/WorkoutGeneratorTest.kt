package dev.jackdonaghy.forge

import org.junit.Assert.*
import org.junit.Test
import kotlin.random.Random

class WorkoutGeneratorTest {
    @Test fun everyDifficultyPreservesTheOfficialTotalTime() {
        val expected = listOf(1460, 1770, 2028)
        assertEquals(expected, Plans.all.map { it.durationSeconds })
        repeat(40) { seed ->
            assertEquals(expected, Plans.prescriptions.map {
                Plans.generate(it.id, Random(seed)).durationSeconds
            })
        }
    }

    @Test fun mainCircuitsRepeatExactlyAndCoverEveryRequiredGroup() {
        Plans.prescriptions.forEach { spec ->
            repeat(60) { seed ->
                val plan = Plans.generate(spec.id, Random(seed))
                val work = plan.steps.filter {
                    it.phase == Phase.EXERCISE && it.section == WorkoutSection.MAIN
                }
                val width = spec.mainGroups.size
                assertEquals(width * spec.mainRounds, work.size)
                val firstRound = work.take(width).map { it.name }
                assertEquals(width, firstRound.distinct().size)
                work.chunked(width).forEach { round ->
                    assertEquals(firstRound, round.map { it.name })
                }
                val available = ExerciseLibrary.catalog(spec.id)
                spec.mainGroups.forEachIndexed { index, group ->
                    assertTrue(available.getValue(group).any { it.name == firstRound[index] })
                }
            }
        }
    }

    @Test fun twoCoreExercisesRepeatInSameOrderForExactlyTwoRounds() {
        Plans.prescriptions.forEach { spec ->
            repeat(50) { seed ->
                val work = Plans.generate(spec.id, Random(seed)).steps.filter {
                    it.phase == Phase.EXERCISE && it.section == WorkoutSection.CORE
                }
                assertEquals(4, work.size)
                assertNotEquals(work[0].name, work[1].name)
                assertEquals(work[0].name, work[2].name)
                assertEquals(work[1].name, work[3].name)
                assertEquals(2, work.map { it.name }.distinct().size)
                assertTrue(ExerciseLibrary.catalog(spec.id)
                    .getValue(MovementGroup.CORE_BRACE).any { it.name == work[0].name })
                assertTrue(ExerciseLibrary.catalog(spec.id)
                    .getValue(MovementGroup.CORE_SIDE).any { it.name == work[1].name })
            }
        }
    }

    @Test fun exerciseSelectionsAreSeededForTestingAndVaryBetweenSessions() {
        Plans.prescriptions.forEach { spec ->
            val selections = (0..45).map { seed ->
                Plans.generate(spec.id, Random(seed)).steps
                    .filter { it.phase == Phase.EXERCISE }
                    .map { it.name }
            }
            assertTrue("Expected variety for "+spec.id, selections.distinct().size > 15)
            assertEquals(Plans.generate(spec.id, Random(27)), Plans.generate(spec.id, Random(27)))
        }
    }

    @Test fun everyExerciseHasSpecificGuidanceAndEveryStepHasTime() {
        Plans.prescriptions.forEach { spec ->
            repeat(60) { seed ->
                val steps = Plans.generate(spec.id, Random(seed)).steps
                assertTrue(steps.all { it.seconds > 0 })
                val exerciseSteps = steps.filter { it.phase == Phase.EXERCISE }
                assertTrue(exerciseSteps.all {
                    it.guidance.isNotBlank() && it.guidance.length < 120 &&
                        !it.guidance.startsWith("Move with control")
                })
                assertTrue(steps.filter { it.phase == Phase.REST }.all {
                    it.guidance.startsWith("Next: ")
                })
            }
        }
    }

    @Test fun sectionsAppearInOrderAndHaveCorrectFinisherTransition() {
        Plans.prescriptions.forEach { spec ->
            val plan = Plans.generate(spec.id, Random(41))
            assertEquals(
                listOf(WorkoutSection.WARMUP, WorkoutSection.MAIN,
                    WorkoutSection.CORE, WorkoutSection.COOLDOWN),
                plan.steps.map { it.section }.distinct()
            )
            val lastMainRest = plan.steps.last {
                it.section == WorkoutSection.MAIN && it.phase == Phase.REST
            }
            assertTrue(lastMainRest.guidance.contains("core finisher"))
            val lastCoreRest = plan.steps.last {
                it.section == WorkoutSection.CORE && it.phase == Phase.REST
            }
            assertTrue(lastCoreRest.guidance.contains("cooldown"))
        }
    }

    @Test fun unknownWorkoutCannotSilentlySelectWrongDifficulty() {
        try {
            Plans.generate("not-a-workout", Random(0))
            fail("Should reject unknown workout")
        } catch (expected: IllegalArgumentException) {
            assertTrue(expected.message?.contains("Unknown workout") == true)
        }
    }
}
