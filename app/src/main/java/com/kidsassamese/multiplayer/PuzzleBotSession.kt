package com.kidsassamese.multiplayer

import com.kidsassamese.domain.model.KidsAssameseGame
import com.kidsassamese.domain.model.Difficulty
import com.kidsassamese.domain.model.LearningStepMode
import com.kidsassamese.domain.model.MultiplayerMode
import com.kidsassamese.domain.model.MultiplayerSession
import com.kidsassamese.engine.KidsAssameseEngine
import com.kidsassamese.engine.KidsAssameseGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsAssameseGame? = null
    private var botGame: KidsAssameseGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsAssameseGenerator.generate(seed, 1, difficulty)
        val game = KidsAssameseEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsAssameseGame? = playerGame

    fun applyPlayerAction(game: KidsAssameseGame, action: (KidsAssameseGame) -> KidsAssameseGame): KidsAssameseGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsAssameseGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            LearningStepMode.LEARN -> KidsAssameseEngine.nextStep(game)
            LearningStepMode.TRACE -> {
                var traced = game
                repeat(8) {
                    traced = KidsAssameseEngine.addTracePoint(traced, 0.5f, 0.5f)
                }
                KidsAssameseEngine.completeTrace(traced)
            }
            LearningStepMode.QUIZ -> {
                val answer = KidsAssameseEngine.botQuizAnswer(game) ?: return game
                KidsAssameseEngine.selectQuizAnswer(game, answer)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsAssameseGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = KidsAssameseEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
