plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlinAndroid)
}

android {
    namespace = "com.allesplayer.library"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {

        debug {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    sourceSets {
        named("main") {
            res.srcDirs(
                "src/main/res",
                "src/main/res-sw",
                "taku_res"
            )
        }
    }
}

dependencies {
    api(libs.appcompat)
    api(libs.material)
    //Okhttp
    api(libs.okhttp)
    api(libs.rxjava)
    api(libs.reactivex.rxandroid)
    //图片coil
    api(libs.coil)
    api (libs.coil.gif)
    api(libs.coil.video)
    api(libs.glide.transformations) // 高斯模糊
    //json
    api (libs.alibaba.fastjson)
}