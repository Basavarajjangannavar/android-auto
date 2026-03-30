package com.baja.androidauto.car

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

class MainSession : Session() {

    override fun onCreateScreen(intent: Intent): Screen {
        return MainScreen(carContext)
    }
}
