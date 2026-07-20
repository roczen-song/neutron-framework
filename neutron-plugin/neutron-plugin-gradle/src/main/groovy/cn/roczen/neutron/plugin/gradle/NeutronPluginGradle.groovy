package cn.roczen.neutron.plugin.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.JavaExec
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test

class NeutronPluginGradle implements Plugin<Project> {
    @Override
    void apply(Project project) {
        project.tasks.withType(JavaCompile).configureEach {
            it.options.encoding = "UTF-8"
            it.options.compilerArgs.addAll([
                    '-parameters',
                    "--enable-preview",
                    '-Xjcov'
            ])
            it.options.annotationProcessorPath = project.configurations.annotationProcessor
        }
        project.tasks.withType(JavaExec).configureEach {
            it.jvmArgs '--enable-native-access=ALL-UNNAMED'
        }
        project.tasks.withType(Test).configureEach {
            it.jvmArgs '--enable-native-access=ALL-UNNAMED'
        }
    }
}
