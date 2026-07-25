
dependencies {
    implementation (project(":neutron-common"))
    implementation (project(":neutron-spring-boot-starter"))
    implementation (libs.spring.boot.starter)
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