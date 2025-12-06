// Top-level build file where you can add configuration options common to all sub-projects/modules.

buildscript {
    val objectVersion by extra("4.0.3") // 使用 Kotlin 的 `extra` 定义版本变量
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath("io.objectbox:objectbox-gradle-plugin:$objectVersion")
    }
}


plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
}