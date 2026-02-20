package com.panicpal.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.panicpal.PanicPalApp
import com.panicpal.data.db.entity.*
import com.panicpal.data.model.*
import com.panicpal.data.repository.PanicPalRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar

class PanicPalViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: PanicPalRepository = (application as PanicPalApp).repository

    val settings: StateFlow<UserSettings> = repo.getSettings()
        .map { it ?: UserSettings() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserSettings())

    val panicEntries: StateFlow<List<PanicEntry>> = repo.getAllPanicEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contacts: StateFlow<List<EmergencyContact>> = repo.getAllContacts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteIndices: StateFlow<List<Int>> = repo.getFavoriteIndices()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val breathingSessions: StateFlow<List<BreathingSession>> = repo.getAllBreathingSessions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedSessionCount: StateFlow<Int> = repo.getCompletedSessionCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val checkIns: StateFlow<List<DailyCheckIn>> = repo.getAllCheckIns()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lessonProgress: StateFlow<List<LessonProgress>> = repo.getAllLessonProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val daysSinceLastAttack: StateFlow<Int> = panicEntries.map { entries ->
        val latest = entries.firstOrNull()
        if (latest != null) {
            val diff = System.currentTimeMillis() - latest.timestamp
            (diff / (1000 * 60 * 60 * 24)).toInt()
        } else -1
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), -1)

    init {
        viewModelScope.launch {
            if (repo.getSettingsOnce() == null) {
                repo.insertSettings(UserSettings())
            }
        }
    }

    fun updateSettings(settings: UserSettings) = viewModelScope.launch {
        repo.updateSettings(settings)
    }

    fun completeOnboarding(pattern: BreathingPattern) = viewModelScope.launch {
        val current = repo.getSettingsOnce() ?: UserSettings()
        repo.updateSettings(current.copy(
            onboardingCompleted = true,
            defaultPattern = pattern.name
        ))
    }

    fun savePanicEntry(entry: PanicEntry) = viewModelScope.launch {
        repo.insertPanicEntry(entry)
    }

    fun deletePanicEntry(entry: PanicEntry) = viewModelScope.launch {
        repo.deletePanicEntry(entry)
    }

    fun saveContact(contact: EmergencyContact) = viewModelScope.launch {
        repo.insertContact(contact)
    }

    fun deleteContact(contact: EmergencyContact) = viewModelScope.launch {
        repo.deleteContact(contact)
    }

    fun toggleFavorite(index: Int) = viewModelScope.launch {
        if (favoriteIndices.value.contains(index)) {
            repo.deleteFavoriteByIndex(index)
        } else {
            repo.insertFavorite(FavoriteReassurance(messageIndex = index))
        }
    }

    fun saveBreathingSession(session: BreathingSession) = viewModelScope.launch {
        repo.insertBreathingSession(session)
    }

    fun saveCheckIn(checkIn: DailyCheckIn) = viewModelScope.launch {
        repo.insertCheckIn(checkIn)
    }

    fun deleteCheckIn(checkIn: DailyCheckIn) = viewModelScope.launch {
        repo.deleteCheckIn(checkIn)
    }

    fun markLessonRead(index: Int) = viewModelScope.launch {
        repo.insertLessonProgress(LessonProgress(index, true, System.currentTimeMillis()))
    }

    fun clearAllData() = viewModelScope.launch {
        repo.clearAllData()
    }

    // Stats helpers
    fun getWeekEntries(): List<PanicEntry> {
        val weekAgo = System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000L
        return panicEntries.value.filter { it.timestamp >= weekAgo }
    }

    fun getMonthEntries(): List<PanicEntry> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.MONTH, -1)
        return panicEntries.value.filter { it.timestamp >= cal.timeInMillis }
    }

    fun getTopTriggers(entries: List<PanicEntry>): List<Pair<String, Int>> {
        return entries.flatMap { it.triggerTags.split(",").filter { t -> t.isNotBlank() } }
            .groupBy { it.trim() }
            .map { it.key to it.value.size }
            .sortedByDescending { it.second }
            .take(3)
    }

    fun getTechniqueEffectiveness(entries: List<PanicEntry>): List<Pair<String, Int>> {
        return entries.flatMap { it.techniquesUsed.split(",").filter { t -> t.isNotBlank() } }
            .groupBy { it.trim() }
            .map { it.key to it.value.size }
            .sortedByDescending { it.second }
    }
}
