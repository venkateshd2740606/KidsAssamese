package com.kidsassamese.engine

import com.kidsassamese.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class KidsAssameseEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsAssameseEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsAssameseEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = KidsAssameseEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsAssameseEngine.createInitialGame(level)
        game = KidsAssameseEngine.nextStep(game)
        game = KidsAssameseEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(KidsAssameseEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsAssameseEngine.createInitialGame(level)
        game = KidsAssameseEngine.nextStep(game)
        game = KidsAssameseEngine.completeTrace(game)
        game = KidsAssameseEngine.nextStep(game)
        game = KidsAssameseEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsAssameseEngine.createInitialGame(level)
        game = KidsAssameseEngine.nextStep(game)
        repeat(KidsAssameseEngine.TRACE_MIN_POINTS) { game = KidsAssameseEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = KidsAssameseGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsAssameseEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = KidsAssameseGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsAssameseGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsAssameseEngine.createInitialGame(level)
        game = KidsAssameseEngine.nextStep(game)
        game = KidsAssameseEngine.completeTrace(game)
        game = KidsAssameseEngine.nextStep(game)
        assertTrue(KidsAssameseEngine.canApplyHint(game))
        val hinted = KidsAssameseEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
