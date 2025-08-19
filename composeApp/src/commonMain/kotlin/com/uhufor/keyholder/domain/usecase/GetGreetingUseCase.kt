package com.uhufor.keyholder.domain.usecase

import com.uhufor.keyholder.domain.repository.GreetingRepository

class GetGreetingUseCase(private val repository: GreetingRepository) {
    operator fun invoke(): String = repository.getGreeting()
}
