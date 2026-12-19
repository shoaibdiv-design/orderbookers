plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.shobi.fieldtracker"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.shobi.fieldtracker"
        minSdk = 26
        targetSdk = 35
        versionCode = 27
        versionName = "2.2.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.google.android.gms:play-services-location:21.3.0")
    // Barcode scanning through Google Play services (no camera permission needed).
    implementation("com.google.android.gms:play-services-code-scanner:16.1.0")
}
