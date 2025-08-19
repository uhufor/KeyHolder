package com.uhufor.keyholder.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.uhufor.keyholder.presentation.component.MainComponent
import com.uhufor.keyholder.presentation.component.MainEvent


@Composable
fun MainContent(
    component: MainComponent,
    modifier: Modifier = Modifier,
) {
    val model by component.model.subscribeAsState()

    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = model.greeting,
            modifier = Modifier.align(Alignment.Center),
        )
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth(),
        ) {
            Button(onClick = { component.eventSink(MainEvent.OnClickCountPlus) }) {
                Text(text = "Inc")
            }
            Text(text = "${model.count}")
            Button(onClick = { component.eventSink(MainEvent.OnClickCountMinus) }) {
                Text(text = "Dec")
            }
        }
    }
}
