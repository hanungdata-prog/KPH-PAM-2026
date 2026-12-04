import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
}

val buatKunciRahasia = tasks.register("buatKunciRahasia") {
    val keluaran = layout.buildDirectory.dir("generated/kunci/kotlin")
    val kunci = providers.fileContents(rootProject.layout.projectDirectory.file("local.properties")).asText
        .map { isi ->
            isi.lines()
                .firstOrNull { it.substringBefore("=").trim() == "GEMINI_API_KEY" }
                ?.substringAfter("=")
                ?.trim()
                .orEmpty()
        }
        .orElse("")
    inputs.property("kunci", kunci)
    outputs.dir(keluaran)
    doLast {
        val berkas = keluaran.get().file("com/hanung/handson/p10/KunciRahasia.kt").asFile
        berkas.parentFile.mkdirs()
        berkas.writeText("package com.hanung.handson.p10\n\nconst val GEMINI_API_KEY = \"${kunci.get()}\"\n")
    }
}

kotlin {
    jvm()

    android {
        namespace = "com.hanung.handson"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }

    sourceSets {
        commonMain {
            kotlin.srcDir(buatKunciRahasia)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kotlinx.coroutinesCore)
            implementation(libs.navigation.compose)
            implementation(libs.kotlinx.serializationJson)
            implementation(libs.ktor.clientCore)
            implementation(libs.ktor.clientContentNegotiation)
            implementation(libs.ktor.serializationKotlinxJson)
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
        }
        androidMain.dependencies {
            implementation(libs.ktor.clientOkhttp)
            implementation(libs.sqldelight.androidDriver)
            implementation(libs.androidx.core.ktx)
        }
        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutinesSwing)
            implementation(libs.ktor.clientOkhttp)
            implementation(libs.sqldelight.sqliteDriver)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.koin.test)
        }
    }
}


compose.desktop {
    application {
        mainClass = "com.hanung.handson.MainKt"
    }
}
