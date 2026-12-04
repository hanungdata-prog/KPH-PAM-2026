plugins {
    alias(libs.plugins.kotlinJvm)
    application
}

dependencies {
    implementation(libs.kotlinx.coroutinesCore)
}

application {
    mainClass = "MainKt"
}
