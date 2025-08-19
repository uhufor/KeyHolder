package com.uhufor.keyholder.presentation.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import com.uhufor.keyholder.domain.usecase.GetGreetingUseCase
import kotlinx.serialization.Serializable

interface RootComponent {
    val childStack: Value<ChildStack<*, Child>>

    sealed interface Child {
        class MainChild(val component: MainComponent) : Child
        // add here
    }
}

class DefaultRootComponent(
    componentContext: ComponentContext,
    private val getGreetingUseCase: GetGreetingUseCase,
) : RootComponent, ComponentContext by componentContext {
    private val navigation = StackNavigation<Configuration>()

    override val childStack: Value<ChildStack<*, RootComponent.Child>> = childStack(
        source = navigation,
        serializer = Configuration.serializer(),
        initialConfiguration = Configuration.Main,
        handleBackButton = true,
        childFactory = ::createChild,
    )

    private fun createChild(
        config: Configuration,
        componentContext: ComponentContext,
    ): RootComponent.Child = when (config) {
        is Configuration.Main -> {
            RootComponent.Child.MainChild(component = mainComponent(componentContext))
        }
        // add here
    }

    private fun mainComponent(
        componentContext: ComponentContext,
    ): MainComponent {
        return DefaultMainComponent(
            componentContext = componentContext,
            getGreetingUseCase = getGreetingUseCase
        )
    }

    @Serializable
    private sealed class Configuration {
        @Serializable
        data object Main : Configuration()
    }
}
