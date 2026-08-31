plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    jvm()

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.bundles.compose.core)
                implementation(libs.kdroidfilter.composeMediaPlayer.video)
            }
        }
        jvmMain {
            dependencies {
                run {
                    val osName = System.getProperty("os.name")
                    val targetOs = when {
                        osName == "Mac OS X" -> "macos"
                        osName.startsWith("Win") -> "windows"
                        osName.startsWith("Linux") -> "linux"
                        else -> return@run
                    }
                    val osArch = System.getProperty("os.arch")
                    val targetArch = when (osArch) {
                        "x86_64", "amd64" -> "x64"
                        "aarch64" -> "arm64"
                        else -> return@run
                    }
                    implementation("org.jetbrains.skiko:skiko-awt-runtime-$targetOs-$targetArch:${libs.versions.skiko.get()}")
                }
            }
        }
    }
}

compose.desktop {
    application {
        mainClass = "sample.MainKt"
    }
}
