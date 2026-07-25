dependencies {
    implementation(platform(libs.bom.spring.boot))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.logback)

    testImplementation(platform(libs.bom.junit))
    testImplementation(libs.junit)
    testImplementation(libs.junit.jupiter)
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    implementation("com.alibaba.fastjson2:fastjson2:2.0.62")
    implementation(libs.spring.boot.starter)
}

//compileJava.options.compilerArgs.add '-parameters'

publishing {
    repositories {
        mavenLocal()
    }
}
