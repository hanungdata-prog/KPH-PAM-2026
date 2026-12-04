import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":shared"))
    implementation(libs.ktor.clientCore)
    implementation(compose.desktop.currentOs)
    implementation(libs.kotlinx.coroutinesSwing)
    implementation(libs.compose.material3)
    implementation(libs.androidx.lifecycle.viewmodelCompose)
}

compose.desktop {
    application {
        mainClass = "com.hanung.laporkampus.MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Deb)
            packageName = "LaporKampus"
            packageVersion = "1.0.0"
        }
    }
}

tasks.register<JavaExec>("ambilGambar") {
    group = "laporkampus"
    mainClass = "com.hanung.laporkampus.AmbilGambarKt"
    classpath = sourceSets["main"].runtimeClasspath
    workingDir = rootDir
}
