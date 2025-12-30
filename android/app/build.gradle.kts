plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.f_u_f_p"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = "21.3.6528147"

    defaultConfig {
        applicationId = "com.example.f_u_f_p"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // ✅ لازم تتعرّف
    signingConfigs {
        getByName("debug") {
            // الافتراضي
        }
    }

    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("debug")
        }

        getByName("release") {
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
            isShrinkResources = false
        }

        // Flutter profile build
        getByName("profile") {
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
            isShrinkResources = false
            matchingFallbacks += listOf("debug", "release")
        }
    }
}

dependencies {
    implementation(project(":unityLibrary"))
}

flutter {
    source = "../.."
}
