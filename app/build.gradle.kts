// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.nightline.ng"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nightline.ng"
        if (providers.gradleProperty("nightlinePreview").isPresent) applicationIdSuffix = ".preview"
        minSdk = 24
        targetSdk = 35
        resourceConfigurations += listOf("fa","en")
        versionCode = 18
        versionName = "1.2.8"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    splits {
        abi {
            isEnable = true
            reset()
            include("arm64-v8a", "armeabi-v7a")
            isUniversalApk = false
        }
    }

    // Release signing only from CI environment (owner secrets); no key,
    // path or password is ever in the repository. Absent = no signing
    // config at all, so debug builds and fork PRs are unaffected.
    signingConfigs {
        val keystorePath = System.getenv("NIGHTLINE_KEYSTORE_PATH")
        if (!keystorePath.isNullOrBlank()) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("NIGHTLINE_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("NIGHTLINE_KEY_ALIAS")
                keyPassword = System.getenv("NIGHTLINE_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            // CI artifacts without an owner signing key still use the debug key.
            val compact=project.providers.gradleProperty("compactArtifact").isPresent
            isMinifyEnabled=compact
            isShrinkResources=compact
            if(compact) {
                isDebuggable=false
                proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"),"proguard-rules.pro")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
    }
}

dependencies {
    implementation(files("../engines/manager/libs/ca.psiphon.aar"))
    implementation(project(":core:design"))
    implementation(project(":core:smartconnect"))
    implementation(project(":engines:api"))
    implementation(project(":engines:manager"))
    implementation(project(":network:vpn"))

    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation(platform("androidx.compose:compose-bom:2024.11.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.animation:animation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.8.4")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    // Periodic subscription refresh. 2.10.0 matches this AGP/compileSdk era;
    // newer lines need a toolchain bump first.
    implementation("androidx.work:work-runtime-ktx:2.10.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // QR import only (Apache-2.0, API 24+). Maintenance-mode library with a
    // deprecated camera API; CameraX is the long-term replacement. First CI
    // must check its transitive deps and merged manifest.
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")

    testImplementation("junit:junit:4.13.2")
}

// Optional host-side rendering smoke test. Never packaged in the app.
if (providers.gradleProperty("uiSmoke").isPresent) {
    android.sourceSets.getByName("test").java.srcDir("src/uiSmoke/java")
    android.testOptions.unitTests.isIncludeAndroidResources = true
    dependencies { testImplementation("org.robolectric:robolectric:4.14.1") }
    tasks.withType<Test>().configureEach {
        maxHeapSize = "1500m"
        System.getenv("ROBOLECTRIC_SDK_DIR")?.let {
            systemProperty("robolectric.dependency.dir", it)
            systemProperty("robolectric.offline", "true")
        }
    }
}
