package com.kidsassamese.data

import com.kidsassamese.domain.model.Difficulty
import com.kidsassamese.domain.model.GameStatus
import com.kidsassamese.engine.KidsAssameseEngine
import com.kidsassamese.engine.KidsAssameseGenerator
import com.kidsassamese.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsAssameseGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsAssameseEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsAssameseGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsAssameseEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsAssameseEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
