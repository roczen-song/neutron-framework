package cn.roczen.neutron.plugin.gradle.generate

import cn.roczen.neutron.plugin.gradle.generate.ClassPath.Companion.getPaths
import org.junit.jupiter.api.Test
import java.io.File

open class NeutronClassLoaderTest {

    @Test
    fun test() {
        NeutronClassLoader.init(getPaths().map { File(it) })
        val autowiredable = NeutronClassLoader.get().autowiredable
        println()
    }


}