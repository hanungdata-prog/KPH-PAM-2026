package handson

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun handson1Paralel() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profileDeferred = async { fetchUserProfile("123") }
    val postsDeferred = async { fetchUserPosts("123") }

    println(profileDeferred.await())
    println("Posts: ${postsDeferred.await()}")

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        emit(Random.nextInt(20, 40))
    }
}

fun handson2Sensor() = runBlocking {
    temperatureSensor()
        .filter { it > 30 }
        .map { "⚠️ WARNING: Suhu tinggi terdeteksi: ${it}°C" }
        .collect { warning -> println(warning) }
}

class CounterManager {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value += 1
    }

    fun decrement() {
        if (_count.value > 0) {
            _count.value -= 1
        }
    }

    fun reset() {
        _count.value = 0
    }
}

fun handson3Counter() = runBlocking {
    val counter = CounterManager()
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }

    delay(100)
    counter.increment()
    delay(100)
    counter.increment()
    delay(100)
    counter.decrement()
    delay(100)
    counter.reset()
    delay(100)

    job.cancel()
}
