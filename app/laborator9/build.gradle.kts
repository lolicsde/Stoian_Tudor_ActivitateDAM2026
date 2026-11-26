import java.util.Properties
import kotlin.apply

plugins {
    alias(libs.plugins.android.application)
}

val localProps = Properties().apply{
    rootProject.file("local.properties").inputStream().use{load(it)}
}

android {
    namespace = "com.example.laborator5"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.laborator5"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "ACCUWEATHER_KEY", "\"${localProps.getProperty("ACCUWEATHER_KEY")}\"")
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures{
        buildConfig = true
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}