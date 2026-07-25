package cn.roczen.neutron.plugin.gradle

import cn.roczen.neutron.plugin.gradle.extension.NeutronPluginExtension
import cn.roczen.neutron.plugin.gradle.generate.NeutronClassLoader
import cn.roczen.neutron.plugin.gradle.generate.javascript.NeutronJavascriptGenerator
import cn.roczen.neutron.plugin.gradle.generate.typescript.NeutronTypescriptGenerator
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.FileCollection
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.JavaExec
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import java.io.File
import kotlin.jvm.java

class NeutronPluginGradle : Plugin<Project> {
    private var generated1: Boolean = false
    private var generated2: Boolean = false
    override fun apply(project: Project) {
        val root = NeutronPluginExtension.obtainNeutronExtension(project)
        val typescriptExtension = root.typescript
        val generateExtension = root.generate
        project.tasks.withType(JavaCompile::class.java).configureEach { task: JavaCompile ->
            task.options.encoding = "UTF-8"
            task.options.compilerArgs.addAll(
                listOf(
                    "-parameters",
                    "--enable-preview",
                    "-Xjcov"
                )
            )
            task.options.annotationProcessorPath = project.configurations.named("annotationProcessor").get()
        }

        project.tasks.withType(JavaExec::class.java).configureEach { task: JavaExec ->
            task.jvmArgs("--enable-native-access=ALL-UNNAMED")
        }

        project.tasks.withType(Test::class.java).configureEach { task: Test ->
            task.jvmArgs("--enable-native-access=ALL-UNNAMED")
        }
        val generateJavascriptTask = project.tasks.register("generateJavascript") { task ->
            if (generated1) return@register
            generated1 = true
            val javaExtension = project.extensions.getByType(JavaPluginExtension::class.java)
            val mainSourceSet = javaExtension.sourceSets.getByName("main")
            task.group = "build"
            task.inputs.files(
                mainSourceSet.output.classesDirs
            )
            task.mustRunAfter("compileJava")
            task.doLast {
                val runtimeClasspath: FileCollection = mainSourceSet.runtimeClasspath
                val files = runtimeClasspath.files.filter { file ->
                    generateExtension.scanSkipJars.get().stream().noneMatch { scanSkipJar ->
                        file.name.contains(scanSkipJar)
                    }
                }
                if (files.isEmpty()) return@doLast
                NeutronClassLoader.init(files.toList())
                try {
                    val mainPath = project.layout.projectDirectory.dir("src/main").asFile.absolutePath
                    var saveFileName = mainPath
                    saveFileName += if (generateExtension.path.isPresent) generateExtension.path.get() else "$mainPath/renderer/src/neutron"
                    val file = File("$saveFileName\\neutron-api.js")
                    if (!file.parentFile.exists())
                        file.parentFile.mkdirs()
                    NeutronJavascriptGenerator().generateScriptAndSave(file)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
        val generateTypescriptTask = project.tasks.register("generateTypescript") { task ->
            if (!typescriptExtension.enabled.get()) return@register
            if (generated2) return@register
            generated2 = true
            val javaExtension = project.extensions.getByType(JavaPluginExtension::class.java)
            val mainSourceSet = javaExtension.sourceSets.getByName("main")
            task.group = "build"
            task.inputs.files(
                mainSourceSet.output.classesDirs
            )
            task.mustRunAfter("compileJava")
            task.doLast {
                val runtimeClasspath: FileCollection = mainSourceSet.runtimeClasspath
                val files = runtimeClasspath.files.filter { file ->
                    generateExtension.scanSkipJars.get().stream().noneMatch { scanSkipJar ->
                        file.name.contains(scanSkipJar)
                    }
                }
                if (files.isEmpty()) return@doLast
                NeutronClassLoader.init(files.toList())
                try {
                    val mainPath = project.layout.projectDirectory.dir("src/main").asFile.absolutePath
                    var saveFileName = mainPath
                    saveFileName += if (generateExtension.path.isPresent) generateExtension.path.get() else "$mainPath/renderer/src/neutron"
                    val file = File("$saveFileName\\neutron.ts")
                    if (!file.parentFile.exists())
                        file.parentFile.mkdirs()
                    NeutronTypescriptGenerator().generateScriptAndSave(file)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        project.tasks.named("classes").configure { task ->
            task.finalizedBy(generateJavascriptTask)
        }
        if (typescriptExtension.enabled.getOrElse(false) && typescriptExtension.auto.getOrElse(false)) {
            project.tasks.named("classes").configure { task ->
                task.finalizedBy(generateTypescriptTask)
            }
        }
    }
}
