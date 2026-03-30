package com.baja.androidauto.car

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Template

class DetailScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        return MessageTemplate.Builder("Enjoy the ride with Baja Android Auto!")
            .setTitle("Baja Auto")
            .setHeaderAction(Action.BACK)
            .addAction(
                Action.Builder()
                    .setTitle("Back to Home")
                    .setOnClickListener { screenManager.pop() }
                    .build()
            )
            .build()
    }
}
