package com.kidsassamese.di

import android.content.Context
import androidx.room.Room
import com.kidsassamese.data.local.database.KidsAssameseDatabase
import com.kidsassamese.data.local.database.dao.AchievementDao
import com.kidsassamese.data.local.database.dao.ChallengeDao
import com.kidsassamese.data.local.database.dao.EconomyDao
import com.kidsassamese.data.local.database.dao.GameDao
import com.kidsassamese.data.local.database.dao.ProfileDao
import com.kidsassamese.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsAssameseDatabase =
        Room.databaseBuilder(context, KidsAssameseDatabase::class.java, "kidsassamese.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsAssameseDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsAssameseDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsAssameseDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsAssameseDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsAssameseDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsAssameseDatabase): ProfileDao = db.profileDao()
}
