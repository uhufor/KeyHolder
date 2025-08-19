package com.uhufor.keyholder.presentation.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.uhufor.keyholder.domain.usecase.GetGreetingUseCase

sealed interface MainEvent {
    data object OnClickCountPlus : MainEvent
    data object OnClickCountMinus : MainEvent
}

interface MainComponent {
    val model: Value<Model>

    fun eventSink(event: MainEvent)

    data class Model(
        val greeting: String,
        val count: Int,
    )
}

class DefaultMainComponent(
    componentContext: ComponentContext,
    getGreetingUseCase: GetGreetingUseCase,
) : MainComponent, ComponentContext by componentContext {

    override val model: MutableValue<MainComponent.Model> = MutableValue(
        initialValue = MainComponent.Model(
            greeting = getGreetingUseCase.invoke(),
            count = 0,
        )
    )

    override fun eventSink(event: MainEvent) {
        when (event) {
            MainEvent.OnClickCountPlus -> {
                model.compareAndSet(
                    model.value,
                    model.value.copy(count = model.value.count + 1)
                )
            }

            MainEvent.OnClickCountMinus -> {
                model.compareAndSet(
                    model.value,
                    model.value.copy(count = model.value.count - 1)
                )
            }
        }
    }
}
