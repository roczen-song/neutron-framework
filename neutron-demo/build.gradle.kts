import org.gradle.internal.execution.caching.CachingState.enabled

plugins {
    java
    id("application")
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
    id("cn.roczen.neutron.plugin.gradle") version "0.0.1"
    id("cn.roczen.neutron.plugin.deploy") version "0.0.1"
}
description = "neutron-demo"

project.java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}
repositories {
    mavenLocal()
    mavenCentral()
}
application {
    mainClass = "cn.roczen.neutron.demo.NeutronDemoApplication"
}
dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation(project(":neutron-spring-boot-starter"))
    compileOnly(project(":neutron-plugin:neutron-plugin-dev-node"))
//    compileOnly project(":neutron-plugin:neutron-plugin-dev-typescript")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(libs.logback)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    implementation(platform(libs.bom.spring.boot))
    testImplementation(platform(libs.bom.junit))
    testImplementation(libs.junit)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}


neutron {
    generate{
        path.set("/renderer/src/neutron")
    }
    typescript {
        enabled.set(true)
    }
    deploy {
        appName.set("neutron-demo")
        version = "0.0.1"
        enabled.set(true)
    }
}
