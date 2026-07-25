package cn.roczen.neutron.plugin.gradle.generate;

import cn.roczen.neutron.plugin.gradle.generate.ClassPath.Companion.getPaths
import cn.roczen.neutron.plugin.gradle.generate.javascript.NeutronJavascriptGenerator
import cn.roczen.neutron.plugin.gradle.generate.typescript.NeutronTypescriptGenerator
import org.junit.jupiter.api.Test
import java.io.File

class NeutronJavascriptGeneratorTest {

    @Test
    fun test() {
        NeutronClassLoader.init(getPaths().map { File(it) })
        val generator = NeutronJavascriptGenerator()
        val result = generator.generateScript()
        println(result)
    }
}
