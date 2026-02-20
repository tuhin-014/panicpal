package com.panicpal.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.panicpal.data.db.dao.*
import com.panicpal.data.db.entity.*

@Database(
    entities = [
        PanicEntry::class,
        EmergencyContact::class,
        FavoriteReassurance::class,
        BreathingSession::class,
        DailyCheckIn::class,
        UserSettings::class,
        LessonProgress::class
    ],
    version = 1,
    exportSchema = true
)
abstract class PanicPalDatabase : RoomDatabase() {
    abstract fun panicEntryDao(): PanicEntryDao
    abstract fun emergencyContactDao(): EmergencyContactDao
    abstract fun favoriteReassuranceDao(): FavoriteReassuranceDao
    abstract fun breathingSessionDao(): BreathingSessionDao
    abstract fun dailyCheckInDao(): DailyCheckInDao
    abstract fun userSettingsDao(): UserSettingsDao
    abstract fun lessonProgressDao(): LessonProgressDao

    companion object {
        @Volatile
        private var INSTANCE: PanicPalDatabase? = null

        fun getDatabase(context: Context): PanicPalDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PanicPalDatabase::class.java,
                    "panicpal_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
