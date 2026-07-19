
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    kotlin("kapt")
    id("com.google.dagger.hilt.android")
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.0"
}
val apikey: String by project

android {
    namespace = "com.example.doan"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.doan"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // Thêm dòng này:
        buildConfigField("String", "API_KEY", "\"$apikey\"")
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
        buildConfig = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3" // tùy phiên bản Compose
    }

}
kapt {
    correctErrorTypes = true
}
val ktor_version = "2.3.4" // hoặc phiên bản mới nhất
dependencies {
    // AndroidX & Compose BOM
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))

    // Compose
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.room.common.jvm)
    implementation(libs.androidx.datastore.core.android)
    implementation(libs.androidx.datastore.preferences.core.android)
    implementation(libs.androidx.sqlite.bundled.android)
    implementation(libs.firebase.crashlytics.buildtools)

    // Debug tools
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Unit test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    // Room
    implementation(libs.androidx.room.runtime)
    //noinspection KaptUsageInsteadOfKsp
    kapt(libs.androidx.room.compiler)
    implementation(libs.androidx.room.ktx)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)


    implementation(libs.kotlinx.serialization.json)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.ktor.client.core)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.koin.android)

    implementation(libs.ktor.client.core.v234)
    //noinspection UseTomlInstead
    implementation("io.ktor:ktor-client-cio:$ktor_version")
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.client.logging)
    implementation(libs.kermit)
    implementation(libs.coil.compose)

    implementation(libs.ui)
    //noinspection UseTomlInstead
    implementation("androidx.compose.material:material:1.7.8")
    implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.activity.compose)
    implementation(libs.koin.androidx.compose)

    //noinspection GradleDependency
    implementation(libs.material3) // hoặc version mới hơn
    //noinspection UseTomlInstead,GradleDependency
    implementation("androidx.compose.material3:material3-window-size-class:1.3.2")

    // Compose UI
    implementation (libs.ui)
    implementation (libs.material)
    implementation (libs.ui.tooling.preview)
    debugImplementation (libs.ui.tooling)

// Compose ViewModel
    implementation (libs.lifecycle.viewmodel.compose)

    implementation(kotlin("stdlib"))
    //noinspection UseTomlInstead
    kapt(libs.dagger.compiler)

    // Ktor Client Core
//    implementation(libs.ktor.client.core.vktorversion)

    // Ktor Client Engine (bạn đang dùng CIO)
    implementation(libs.ktor.ktor.client.cio)

    // Ktor Client Content Negotiation (thường cần cho việc xử lý JSON)
//    implementation(libs.ktor.client.content.negotiation.vktorversion)

    // Ktor Serialization (ví dụ với kotlinx.serialization JSON)
//    implementation(libs.ktor.serialization.kotlinx.json.vktorversion)



}
