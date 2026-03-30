package com.baja.androidauto.car

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.CarIcon
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import androidx.core.graphics.drawable.IconCompat

class MainScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val row1 = Row.Builder()
            .setTitle("Welcome to Baja Android Auto")
            .addText("Your car companion app")
            .build()

        val row2 = Row.Builder()
            .setTitle("Status")
            .addText("Connected and ready")
            .build()

        val pane = Pane.Builder()
            .addRow(row1)
            .addRow(row2)
            .addAction(
                Action.Builder()
                    .setTitle("Get Started")
                    .setOnClickListener { screenManager.push(DetailScreen(carContext)) }
                    .build()
            )
            .build()

        return PaneTemplate.Builder(pane)
            .setTitle("Baja Auto")
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}
