plugins {
    id("com.android.application")
}

android {
    namespace = "org.noff.diag.fgsprobe"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    lint {
        disable += "ExpiredTargetSdkVersion"
    }

    defaultConfig {
        applicationId = "org.noff.diag.fgsprobe"
        minSdk = 28
        targetSdk = 28
        versionCode = 1
        versionName = "0.1.0-scaffold"
    }

    flavorDimensions += "apiProfile"

    productFlavors {
        create("p1Api28") {
            dimension = "apiProfile"
            minSdk = 28
            targetSdk = 28
        }
        create("p1Api31") {
            dimension = "apiProfile"
            minSdk = 28
            targetSdk = 31
        }
        create("p1Api35Fgs") {
            dimension = "apiProfile"
            minSdk = 28
            targetSdk = 35
        }
        create("p1Api36Fgs") {
            dimension = "apiProfile"
            minSdk = 28
            targetSdk = 36
        }
    }
}
