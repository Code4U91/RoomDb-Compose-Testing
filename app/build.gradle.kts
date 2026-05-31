import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.roomdbtesting"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.roomdbtesting"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        val localProperties = Properties().apply {
            load(rootProject.file("local.properties").inputStream())

        }

        val apiKey = localProperties.getProperty("API_KEY").orEmpty()

        buildConfigField("String", "API_KEY", apiKey)

        testInstrumentationRunner = "com.example.roomdbtesting.HiltTestRunner"
            //"androidx.test.runner.AndroidJUnitRunner"

        buildFeatures {
            buildConfig = true
        }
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
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.runner)
    implementation(libs.androidx.navigation.compose)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // navigation testing
    androidTestImplementation (libs.androidx.navigation.testing)

    // google truth
    testImplementation(libs.truth)
    androidTestImplementation(libs.truth)

    // room database
    implementation(libs.androidx.room.runtime)
    // If this project uses any Kotlin source, use Kotlin Symbol Processing (KSP)
    // See Add the KSP plugin to your project
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.room.ktx)

    // HILT
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)

    // Hilt Testing
    // For instrumented tests.
    androidTestImplementation("com.google.dagger:hilt-android-testing:2.57")
    // ...with Kotlin.
    kaptAndroidTest("com.google.dagger:hilt-android-compiler:2.57")


    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    // COROUTINES
    implementation(libs.kotlinx.coroutines.android)
    testImplementation(libs.kotlinx.coroutines.test)

}