plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlinAndroid)
    id("io.objectbox")
}

android {
    namespace = "com.hypaintbrush.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.hypaintbrush.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        ndk {
            abiFilters.add("armeabi-v7a")
            abiFilters.add("arm64-v8a")
            abiFilters.add("x86")
            abiFilters.add("x86_64")
        }
    }
    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true
    }

    signingConfigs {
        create("config") {
            storeFile = file(project.property("StoreFile") as String)
            storePassword = project.property("StorePassword") as String
            keyAlias = project.property("KeyAlias") as String
            keyPassword = project.property("KeyPassword") as String
        }
    }

    buildTypes {
        getByName("debug") {
            // 给包名添加后缀
            // applicationIdSuffix = ".debug"
            // 调试模式开关
            isDebuggable = true
            isJniDebuggable = true
            // 移除无用的资源
            isShrinkResources = false
            // 代码混淆开关
            isMinifyEnabled = false
            // 日志打印开关
            buildConfigField("boolean", "LOG_ENABLE", "true")
            // 签名
            signingConfig = signingConfigs.getByName("config")
            // 测试服务器的主机地址
            buildConfigField("String", "HOST_URL", "\"https://www.example.com\"") // 正式环境
        }

        getByName("release") {
            // 调试模式开关
            isDebuggable = false
            isJniDebuggable = false
            // 移除无用的资源
            isShrinkResources = true
            // 代码混淆开关
            isMinifyEnabled = true
            // 日志打印开关
            buildConfigField("boolean", "LOG_ENABLE", "false")
            // 签名
            signingConfig = signingConfigs.getByName("config")
            // 服务器地址
            buildConfigField("String", "HOST_URL", "\"https://www.example.com\"") // 正式环境
            // 混淆配置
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

    kotlin {
        jvmToolchain(17) // 设置 Kotlin 编译目标为 17
    }

    lint {
        baseline = file("lint-baseline.xml")
    }

}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar", "*.aar"))))
    implementation(fileTree(mapOf("dir" to "taku_libs", "include" to listOf("*.jar", "*.aar"))))
    //library
    implementation(project(":library"))
    implementation(libs.leanback)
    implementation(libs.glide)
    //kotlin
    implementation(libs.kotlin.annotations.jvm)
    //mmkv don't update
    implementation(libs.mmkv)
    //refresh
    implementation(libs.refresh.layout.kernel)
    implementation(libs.refresh.header.material)
    //lottie
    implementation(libs.lottie)
    //aop
    implementation(libs.aspectjrt)
    //permissions
    implementation(libs.xxpermissions)
    //immersionbar
    implementation(libs.immersionbar)
    //eventbus
    implementation(libs.eventbus)
    //transformers
    implementation(libs.transformers.coil)
    //Anythink (Necessary)
    api("com.anythink.sdk:core-taku:6.5.36.1")
    api("com.anythink.sdk:core-china-taku:6.5.36.1")
    api("com.anythink.sdk:nativead-taku:6.5.36.1")
    api("com.anythink.sdk:banner-taku:6.5.36.1")
    api("com.anythink.sdk:interstitial-taku:6.5.36.1")
    api("com.anythink.sdk:rewardedvideo-taku:6.5.36.1")
    api("com.anythink.sdk:splash-taku:6.5.36.1")
    //Support (Necessary)
    api("com.android.support:appcompat-v7:28.0.0")
    //Kuaishou
    api("com.anythink.sdk:adapter-taku-kuaishou:6.5.36.3")
    api("com.anythink.sdk:sdk-ads-kuaishou:4.9.20.5")
    api("com.android.support:design:28.0.0")
    //Csj
    api("com.anythink.sdk:adapter-taku-csj:6.5.36.6")
    api("com.pangle.cn:ads-sdk-pro:7.2.3.2")
    //Anythink Kuying(Adx) SDK(Necessary)
    api("com.anythink.sdk:adapter-taku-sdm:6.5.36.5")
    api("com.smartdigimkttech.sdk:sdm-sdk-cn:6.5.45")
    //GDT
    api("com.anythink.sdk:adapter-taku-gdt:6.5.36.1")
    api("com.qq.e.union:union:4.660.1530")
}