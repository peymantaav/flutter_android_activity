plugins {
    alias(libs.plugins.compose.compiler)
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.activity_practice"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.activity_practice"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    // فعال‌سازی ویژگی Compose
    buildFeatures {
        compose = true
    }
}

dependencies {
    // برای استفاده از متد registerForActivityResult در MainActivity
    implementation("androidx.activity:activity-ktx:1.8.0")

    // وابستگی‌های ضروری Compose:
    // activity-compose برای setContent در ComponentActivity
    implementation("androidx.activity:activity-compose:1.8.1")

    // استفاده از BOM برای مدیریت خودکار و هماهنگ نسخه‌های Compose
    implementation(platform("androidx.compose:compose-bom:2023.10.00"))

    // پکیج‌های پایه رندر و Material Design
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("com.google.android.material:material:1.11.0")
}

flutter {
    source = "../.."
}