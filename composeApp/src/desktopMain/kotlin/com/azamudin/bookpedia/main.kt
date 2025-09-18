package com.azamudin.bookpedia

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.azamudin.bookpedia.app.App
import com.azamudin.bookpedia.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "CMP-Bookpedia",
        ) {
            App()
        }
    }
}