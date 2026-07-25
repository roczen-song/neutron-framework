dependencies {
    implementation(project(":neutron-common"))
    implementation(project(":neutron-view:neutron-view-facade"))
    implementation(libs.jackson.databind)
    implementation(libs.spring.boot.starter)
    implementation("org.eclipse.platform:org.eclipse.swt.win32.win32.x86_64:3.131.0")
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
repositories {
    maven("https://download.eclipse.org/releases/latest/")
}
tasks.withType<JavaExec> {
    jvmArgs.add("--enable-native-access=org.eclipse.swt.win32.win32.x86_64")
}
