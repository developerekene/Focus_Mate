package com.devekene.focusmate

import android.app.Application
import com.devekene.focusmate.data.local.FocusDatabase
import com.devekene.focusmate.data.local.FocusRepository
import com.devekene.focusmate.data.local.SettingsDataStore
import com.devekene.focusmate.service.NotificationFeedbackHelper
import com.devekene.focusmate.service.TimerEngine

class FocusMateApplication : Application() {

    val database: FocusDatabase by lazy { FocusDatabase.getInstance(this) }
    val repository: FocusRepository by lazy { FocusRepository(database.focusSessionDao()) }
    val settingsDataStore: SettingsDataStore by lazy { SettingsDataStore(this) }
    val feedbackHelper: NotificationFeedbackHelper by lazy { NotificationFeedbackHelper(this) }

    val timerEngine: TimerEngine by lazy {
        TimerEngine(
            context = this,
            repository = repository,
            settingsDataStore = settingsDataStore,
            feedbackHelper = feedbackHelper
        )
    }

    override fun onCreate() {
        super.onCreate()
        feedbackHelper.ensureChannels()
    }
}
