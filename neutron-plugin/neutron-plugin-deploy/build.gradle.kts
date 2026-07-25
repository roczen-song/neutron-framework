import org.gradle.internal.component.external.model.ShadowedImmutableCapability
import org.gradle.kotlin.dsl.publishing

plugins {
    id("java-gradle-plugin")
}

group = "cn.roczen.neutron.plugin"
version = "0.0.1"


repositories {
    mavenCentral()
}
dependencies {
    implementation(gradleApi())
    implementation(localGroovy())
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

gradlePlugin {
    plugins {
        register("neutron-plugin-gradle-deploy") {
            id = "cn.roczen.neutron.plugin.deploy"
            implementationClass = "cn.roczen.neutron.plugin.deploy.NeutronDeployPlugin"
            displayName = "Neutron Deploy Plugin"
            description = "A Gradle plugin for deploying Spring Boot applications"
        }
    }
}
