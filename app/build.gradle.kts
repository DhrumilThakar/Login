plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.authentication"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.authentication"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom)) // Compose BOM
    implementation(platform("com.google.firebase:firebase-bom:33.1.2")) // Firebase BOM

    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Firebase
    implementation ("com.google.firebase:firebase-auth-ktx")

    implementation(libs.firebase.auth) // Use the version catalog alias
    implementation("com.google.firebase:firebase-firestore-ktx") // Keep this if you need Firestore

    // Google Sign-In and Credentials
    implementation(libs.androidx.credentials)
    implementation(libs.androidx.credentials.play.services.auth) // Corrected alias from your toml
    implementation(libs.googleid)
    implementation("com.google.android.gms:play-services-auth:20.7.0") // Corrected dependency with quotes

    // Material Components (already included via androidx.compose.material3 for Compose,
    // but if you are using XML layouts with Material Design Components, this is fine)
    implementation(libs.material)

    // Test dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // For Compose testing
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}