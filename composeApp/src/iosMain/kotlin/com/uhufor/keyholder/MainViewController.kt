package com.uhufor.keyholder

import androidx.compose.ui.window.ComposeUIViewController
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.uhufor.keyholder.di.initKoin
import com.uhufor.keyholder.presentation.RootContent
import com.uhufor.keyholder.presentation.component.RootComponent
import org.koin.core.parameter.parametersOf
import platform.UIKit.UIViewController

@Suppress("FunctionName")
fun MainViewController(): UIViewController {
    val koin = initKoin().koin
    val lifecycle = LifecycleRegistry()
    val root = koin.get<RootComponent>(
        parameters = { parametersOf(DefaultComponentContext(lifecycle)) }
    )

    return ComposeUIViewController { RootContent(root) }
}
