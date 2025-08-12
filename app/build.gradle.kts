plugins {
    id("com.android.application")
    kotlin("android")
    kotlin("kapt")  // add this if you use kapt for Glide
}

android {
    namespace = "com.example.dairyapp"  // keep your existing namespace
    compileSdkVersion(34)                  // updated to 34

    defaultConfig {
        applicationId = "com.example.dairyapp"
        minSdkVersion(26) // must be 26 or higher for adaptive icons
        targetSdkVersion(34)              // updated to 34
        versionCode = 1
        versionName = "1.0"
    }
    lint {
        baseline = file("lint-baseline.xml")
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            // proguardFiles getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}
dependencies {
    implementation(kotlin("stdlib", "1.8.20"))
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.0")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.0")
    testImplementation("junit:junit:4.13.2")

    // For EdgeToEdge API
    implementation("androidx.activity:activity-ktx:1.8.0") // or latest stable

    // Glide for image loading
    implementation("com.github.bumptech.glide:glide:4.15.1")
    kapt("com.github.bumptech.glide:compiler:4.15.1") // if you use annotation processing

    // Picasso for image loading
    implementation("com.squareup.picasso:picasso:2.8")

    // OkHttp for networking
    implementation("com.squareup.okhttp3:okhttp:4.11.0")

    // If you use annotation processing, add this at the top of the file:
    // plugins {
    //     id("kotlin-kapt")
    // }
}
