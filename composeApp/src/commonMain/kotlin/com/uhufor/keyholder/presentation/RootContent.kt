package com.uhufor.keyholder.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.uhufor.keyholder.presentation.component.RootComponent
import com.uhufor.keyholder.presentation.screen.MainContent

@Composable
fun RootContent(
    root: RootComponent,
    modifier: Modifier = Modifier,
) {
    MaterialTheme {
        Children(
            stack = root.childStack,
            modifier = modifier.fillMaxSize(),
            animation = stackAnimation(fade()),
        ) {
            when (val child = it.instance) {
                is RootComponent.Child.MainChild -> MainContent(child.component)
            }
        }
    }
}

