package com.hanung.handson.p10

interface AiRepository {
    suspend fun ask(prompt: String): Result<String>
}
