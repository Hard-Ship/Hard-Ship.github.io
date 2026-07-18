package com.app.personalportfolio

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PersonalPortfolio",
    ) {
        App()
    }
}