package com.hanung.handson.p11.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Unit Test Dasar — Counter")
        Text("Buka: handson/src/commonTest/kotlin/com/hanung/handson/p11/latihan/CounterTest.kt")
        Text("Test sudah ditulis dengan pola Arrange-Act-Assert. Jalankan test-nya lewat IDE (klik ▶️ di sebelah class/fun test) atau `./gradlew :handson:jvmTest`.")
    }
}

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Test Double — Fake ClockProvider")
        Text("Buka: handson/src/commonTest/kotlin/com/hanung/handson/p11/latihan/SessionLoggerTest.kt")
        Text("Lengkapi class FakeClockProvider (delegasikan ke TestTimeSource) dan test-nya, lalu jalankan.")
    }
}

@Composable
fun Handson3Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Koin DI Module")
        Text("Buka: handson/src/commonTest/kotlin/com/hanung/handson/p11/latihan/KoinModuleTest.kt")
        Text("Property `by inject<T>()` dan startKoin(...) sudah dilengkapi. Jalankan `./gradlew :handson:jvmTest`.")
    }
}
