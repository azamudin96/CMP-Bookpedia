package com.azamudin.bookpedia

import androidx.compose.ui.window.ComposeUIViewController
import com.azamudin.bookpedia.app.App
import com.azamudin.bookpedia.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }