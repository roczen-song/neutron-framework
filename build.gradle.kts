import org.gradle.api.tasks.testing.Test
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.internal.impldep.org.eclipse.jgit.diff.DiffDriver

plugins {
    java
    id("maven-publish")
}
allprojects {
    group = "cn.roczen.neutron"
    version = "0.0.1"

    repositories {
        mavenLocal()
        maven("https://maven.aliyun.com/repository/public")
        mavenCentral()
    }
}

val skipModules = setOf("neutron-plugin", "neutron-view", "neutron-component")
subprojects {
    if (skipModules.contains(name)) return@subprojects

    plugins.apply("java-library")
    plugins.apply("maven-publish")
    project.java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(25)
        }
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }
    tasks.withType<JavaCompile> {
        options.compilerArgs.add("-parameters")
        options.encoding = "UTF-8"
    }
////
////
//    project.dependencies.apply {
//        compileOnly(libs.lombok)
//        annotationProcessor(libs.lombok)
//        implementation(platform(libs.bom.spring.boot))
//        implementation(libs.logback)
//
//        testImplementation(platform(libs.bom.junit))
//        testImplementation(libs.junit)
//        testImplementation(libs.junit.jupiter)
//        testCompileOnly(libs.lombok)
//        testAnnotationProcessor(libs.lombok)
//    }
//
    publishing {
        publications {
            create<MavenPublication>("mavenJava") {
                from(components["java"])
            }
        }
        repositories {
            mavenLocal()
        }
    }
    tasks.withType<Test> {
        useJUnitPlatform()
    }
    return@subprojects
}

