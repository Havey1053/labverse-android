plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms)
    alias(libs.plugins.dagger.hilt)
}

android {
    namespace = "com.example.labverse"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.labverse"
        minSdk = 26
        targetSdk = 34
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
    buildFeatures {
        dataBinding = true
        viewBinding = true
    }
}

dependencies {
    implementation(project(":application"))

    implementation(libs.fragment)
    implementation(libs.work.runtime)
    implementation(libs.concurrent.futures)
    implementation(libs.guava)
    implementation(libs.hilt.work)

    implementation(libs.dagger.hilt)
    annotationProcessor(libs.dagger.hilt.compiler)
    implementation(project(":domain"))
    implementation(libs.dagger.hilt)
    annotationProcessor(libs.dagger.hilt.compiler)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)
    implementation(libs.credentials)
    implementation(libs.credentials.play.services)
    implementation(libs.googleid)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.annotation)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation("androidx.work:work-runtime:2.9.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("com.compdf:compdfkit:2.5.0")
    implementation("com.compdf:compdfkit-ui:2.5.0")
    implementation("com.compdf:compdfkit-tools:2.5.1")

    implementation("com.github.bumptech.glide:glide:4.12.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.12.0")
    implementation("androidx.documentfile:documentfile:1.0.1")
}
