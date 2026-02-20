package com.panicpal.data.repository

import com.panicpal.data.db.PanicPalDatabase
import com.panicpal.data.db.entity.*
import kotlinx.coroutines.flow.Flow

class PanicPalRepository(private val db: PanicPalDatabase) {
    // Panic Entries
    fun getAllPanicEntries(): Flow<List<PanicEntry>> = db.panicEntryDao().getAll()
    fun getPanicEntriesSince(since: Long): Flow<List<PanicEntry>> = db.panicEntryDao().getSince(since)
    suspend fun getLatestPanicEntry(): PanicEntry? = db.panicEntryDao().getLatest()
    suspend fun insertPanicEntry(entry: PanicEntry) = db.panicEntryDao().insert(entry)
    suspend fun deletePanicEntry(entry: PanicEntry) = db.panicEntryDao().delete(entry)

    // Emergency Contacts
    fun getAllContacts(): Flow<List<EmergencyContact>> = db.emergencyContactDao().getAll()
    suspend fun getContactCount(): Int = db.emergencyContactDao().getCount()
    suspend fun insertContact(contact: EmergencyContact) = db.emergencyContactDao().insert(contact)
    suspend fun deleteContact(contact: EmergencyContact) = db.emergencyContactDao().delete(contact)

    // Favorites
    fun getFavoriteIndices(): Flow<List<Int>> = db.favoriteReassuranceDao().getFavoriteIndices()
    suspend fun insertFavorite(fav: FavoriteReassurance) = db.favoriteReassuranceDao().insert(fav)
    suspend fun deleteFavoriteByIndex(index: Int) = db.favoriteReassuranceDao().deleteByIndex(index)

    // Breathing Sessions
    fun getAllBreathingSessions(): Flow<List<BreathingSession>> = db.breathingSessionDao().getAll()
    fun getCompletedSessionCount(): Flow<Int> = db.breathingSessionDao().getCompletedCount()
    suspend fun insertBreathingSession(session: BreathingSession) = db.breathingSessionDao().insert(session)

    // Daily Check-Ins
    fun getAllCheckIns(): Flow<List<DailyCheckIn>> = db.dailyCheckInDao().getAll()
    fun getCheckInsSince(since: Long): Flow<List<DailyCheckIn>> = db.dailyCheckInDao().getSince(since)
    suspend fun insertCheckIn(checkIn: DailyCheckIn) = db.dailyCheckInDao().insert(checkIn)
    suspend fun deleteCheckIn(checkIn: DailyCheckIn) = db.dailyCheckInDao().delete(checkIn)

    // Settings
    fun getSettings(): Flow<UserSettings?> = db.userSettingsDao().get()
    suspend fun getSettingsOnce(): UserSettings? = db.userSettingsDao().getOnce()
    suspend fun insertSettings(settings: UserSettings) = db.userSettingsDao().insert(settings)
    suspend fun updateSettings(settings: UserSettings) = db.userSettingsDao().update(settings)

    // Lessons
    fun getAllLessonProgress(): Flow<List<LessonProgress>> = db.lessonProgressDao().getAll()
    suspend fun insertLessonProgress(progress: LessonProgress) = db.lessonProgressDao().insert(progress)

    // Clear all
    suspend fun clearAllData() {
        db.panicEntryDao().deleteAll()
        db.emergencyContactDao().deleteAll()
        db.favoriteReassuranceDao().deleteAll()
        db.breathingSessionDao().deleteAll()
        db.dailyCheckInDao().deleteAll()
        db.lessonProgressDao().deleteAll()
    }
}
