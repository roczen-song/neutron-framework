package cn.roczen.neutron.plugin.gradle.generate;

import cn.roczen.neutron.plugin.gradle.generate.ClassPath.Companion.getPaths
import cn.roczen.neutron.plugin.gradle.generate.typescript.NeutronTypescriptGenerator
import org.junit.jupiter.api.Test
import java.io.File

class NeutronTypescriptGeneratorTest {

    @Test
    fun test() {
        NeutronClassLoader.init(getPaths().map { File(it) })
        val generator = NeutronTypescriptGenerator()
        val result = generator.generateScript()
        println(result)
    }
}
