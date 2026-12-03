package com.hanung.handson.p10

import kotlinx.coroutines.delay

class MockAiRepository : AiRepository {
    override suspend fun ask(prompt: String): Result<String> {
        delay(1000)
        return Result.success(
            "Ini jawaban simulasi (mock) untuk prompt:\n\"$prompt\"\n\n" +
                "Ganti MockAiRepository() dengan RealAiRepository() setelah " +
                "GEMINI_API_KEY di ApiConfig.kt diisi dengan key asli."
        )
    }
}
