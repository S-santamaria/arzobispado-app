plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.arzobispadoapp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.arzobispadoapp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // Íconos extendidos de Material (usados en Catálogo, ej. ícono de eliminar)
    implementation("androidx.compose.material:material-icons-extended")
    // Navegación entre pantallas (Jetpack Navigation Compose)
    implementation("androidx.navigation:navigation-compose:2.9.5")

    // CameraX: acceso a la cámara del dispositivo para el escáner de QR
    implementation("androidx.camera:camera-core:1.3.1")
    implementation("androidx.camera:camera-camera2:1.3.1")
    implementation("androidx.camera:camera-lifecycle:1.3.1")
    implementation("androidx.camera:camera-view:1.3.1")
    // ML Kit: detección y lectura del código QR sobre cada frame de la cámara
    implementation("com.google.mlkit:barcode-scanning:17.2.0")
    // Servicios de ubicación (GPS) para "Mapa y GPS": posición real del usuario
    // y cálculo de cercanía a cada recinto de la red patrimonial.
    implementation("com.google.android.gms:play-services-location:21.3.0")

    // Retrofit: cliente HTTP para consumir la API REST del backend
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    // Permite ver en el Logcat cada petición/respuesta HTTP (útil para debuggear)
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    // Para poder usar corrutinas y viewModelScope al llamar la API desde los ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.1")
}