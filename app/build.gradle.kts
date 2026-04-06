plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
}

android {
    namespace = "com.example.balancedpay"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.balancedpay"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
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
        viewBinding = true
    }
}

dependencies {

    // ✅ Core Android (VERY IMPORTANT)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)

    // ✅ Material (FIXES YOUR ERROR)
    implementation(libs.material)

    // ✅ ConstraintLayout
    implementation(libs.androidx.constraintlayout)

    // ✅ RecyclerView
    implementation(libs.recyclerview)

    // ✅ Room Database
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)

    // ✅ Lifecycle
    implementation(libs.lifecycle.viewmodel)
    implementation(libs.lifecycle.livedata)

    // ✅ Coroutines
    implementation(libs.coroutines)

    // ✅ Charts
    implementation(libs.mpchart)

    // Tests
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}