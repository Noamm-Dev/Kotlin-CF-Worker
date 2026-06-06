plugins {
    kotlin("js") version "1.9.23"
}

repositories {
    mavenCentral()
}

kotlin {
    js {
        binaries.executable()
        browser {
            webpackTask {
                outputFileName = "worker.js"
            }
        }
    }
}