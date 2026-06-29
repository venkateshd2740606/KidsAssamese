package com.kidsassamese.domain.repository

import com.kidsassamese.domain.model.Achievement
import com.kidsassamese.domain.model.ChallengeRecord
import com.kidsassamese.domain.model.ChallengeType
import com.kidsassamese.domain.model.KidsAssameseGame
import com.kidsassamese.domain.model.KidsAssameseLevel
import com.kidsassamese.domain.model.Difficulty
import com.kidsassamese.domain.model.EconomyState
import com.kidsassamese.domain.model.PuzzleProfile
import com.kidsassamese.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsAssameseGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsAssameseGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsAssameseGame?
    suspend fun createEndlessGame(wave: Int): KidsAssameseGame
    suspend fun saveGame(game: KidsAssameseGame): Long
    suspend fun getGame(gameId: Long): KidsAssameseGame?
    suspend fun getInProgressGame(): KidsAssameseGame?
    fun observeInProgressGame(): Flow<KidsAssameseGame?>
    suspend fun completeGame(game: KidsAssameseGame): KidsAssameseGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsAssameseLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsAssameseGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsAssameseGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsAssameseGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidsassamese.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidsassamese.domain.model.UserPreferences) -> com.kidsassamese.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
