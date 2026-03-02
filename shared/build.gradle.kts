import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.google.gms.google.services) apply false
    alias(libs.plugins.kotlinSerialization)
     // alias(libs.plugins.cocoapods) apply false
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.ktor.client.android)
            implementation(libs.ktor.cio.engine)
            implementation(libs.ktor.slf4j)
            implementation(platform("com.google.firebase:firebase-bom:30.0.1"))
            implementation(libs.google.firebase.firestore)
            implementation(libs.firebase.firestore.android)
        }

        commonMain.dependencies {
            // put your Multiplatform dependencies here
            implementation(libs.kotlinx.serialization)
            implementation(libs.kotlin.coroutines.core)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            implementation(libs.kotlinx.serialization)
            implementation(libs.kotlinx.datetime)

            // <=== GIT LIVE FIREBASE SDK ===>
            /*
                implementation(libs.gtLive.firebase.dependency)
                implementation(libs.gtLive.common.dependency)
                implementation(libs.firebase.firestore.v240)
                implementation(libs.firebase.common.v240)
            */

            // KOIN DI
            implementation(libs.koin.core)
            implementation(libs.koin.coroutines)
            implementation(libs.koin.annotation)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }

        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
            // implementation(libs.firebase.firestore.ios)
        }
    }

    // Add CocoaPods configuration
//    cocoapods {
//        summary = "Shared module for Cashitakehomeassessment"
//        homepage = "https://github.com/your-repo"
//        ios.deploymentTarget = "14.1" // Set your minimum iOS version
//        podfile = project.file("../iosApp/Podfile") // Path to your Podfile
//        framework {
//            baseName = "Shared"
//            isStatic = true
//        }
//
//        // Add Firebase pods here
//        pod("FirebaseFirestore")
//        pod("FirebaseAuth") // Add if you need authentication
//        // Add other Firebase pods as needed
//    }
}

android {
    namespace = "com.adebayo.cashitakehomeassessment.shared"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }
}
dependencies {
    implementation(libs.firebase.firestore.common)
}
