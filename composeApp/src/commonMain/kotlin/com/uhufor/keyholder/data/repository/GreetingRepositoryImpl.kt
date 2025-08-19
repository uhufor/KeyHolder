package com.uhufor.keyholder.data.repository

import com.uhufor.keyholder.domain.repository.GreetingRepository
import com.uhufor.keyholder.getPlatform

class GreetingRepositoryImpl : GreetingRepository {
    override fun getGreeting(): String = "Hello, ${getPlatform().name}!"
}
