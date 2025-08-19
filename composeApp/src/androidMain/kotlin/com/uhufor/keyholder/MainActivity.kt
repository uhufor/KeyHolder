package com.uhufor.keyholder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arkivanov.decompose.defaultComponentContext
import com.uhufor.keyholder.presentation.RootContent
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val root = inject<com.uhufor.keyholder.presentation.component.RootComponent>(
            parameters = { parametersOf(defaultComponentContext()) }
        ).value

        setContent {
            RootContent(root)
        }
    }
}
