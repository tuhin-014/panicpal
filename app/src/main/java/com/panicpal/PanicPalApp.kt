package com.panicpal

import android.app.Application
import com.panicpal.data.db.PanicPalDatabase
import com.panicpal.data.repository.PanicPalRepository

class PanicPalApp : Application() {
    val database by lazy { PanicPalDatabase.getDatabase(this) }
    val repository by lazy { PanicPalRepository(database) }
}
