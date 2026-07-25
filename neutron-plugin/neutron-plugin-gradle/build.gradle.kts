plugins {
    kotlin("jvm") version "2.3.21"
    id ("java-gradle-plugin")
}

group = "cn.roczen.neutron.plugin"
version = "0.0.1"


dependencies {
    implementation (gradleApi())
    implementation (localGroovy())
    implementation(libs.asm)
    implementation(libs.logback)
    implementation(platform(libs.bom.spring.boot))
    testImplementation(platform(libs.bom.junit))
    testImplementation(libs.junit)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

gradlePlugin{
    plugins{
        register("neutron-plugin-gradle"){
            id = "cn.roczen.neutron.plugin.gradle"
            implementationClass = "cn.roczen.neutron.plugin.gradle.NeutronPluginGradle"
            displayName = "Neutron Plugin Gradle"
            description = "A Gradle plugin for neutron framework"
        }
    }
}

