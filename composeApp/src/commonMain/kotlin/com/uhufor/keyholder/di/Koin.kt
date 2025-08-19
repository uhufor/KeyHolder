package com.uhufor.keyholder.di

import com.arkivanov.decompose.ComponentContext
import com.uhufor.keyholder.data.repository.GreetingRepositoryImpl
import com.uhufor.keyholder.domain.repository.GreetingRepository
import com.uhufor.keyholder.domain.usecase.GetGreetingUseCase
import com.uhufor.keyholder.presentation.component.DefaultRootComponent
import com.uhufor.keyholder.presentation.component.RootComponent
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(appModule)
}

val appModule = module {
    // Repository
    single<GreetingRepository> { GreetingRepositoryImpl() }

    // UseCase
    factory { GetGreetingUseCase(get()) }

    // Component
    factory<RootComponent> { (componentContext: ComponentContext) ->
        DefaultRootComponent(
            componentContext = componentContext,
            getGreetingUseCase = get(),
        )
    }
}
