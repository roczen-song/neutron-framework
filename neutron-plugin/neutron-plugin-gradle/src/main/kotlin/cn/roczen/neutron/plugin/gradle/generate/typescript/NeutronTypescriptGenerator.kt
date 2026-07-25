package cn.roczen.neutron.plugin.gradle.generate.typescript

import cn.roczen.neutron.plugin.gradle.generate.NeutronClassLoader
import cn.roczen.neutron.plugin.gradle.generate.typescript.generator.NeutronActionGenerator
import cn.roczen.neutron.plugin.gradle.generate.typescript.generator.NeutronModelGenerator
import java.io.File

class NeutronTypescriptGenerator {
    private val loader: NeutronClassLoader = NeutronClassLoader.get()

    fun generateScript(): String {
        val builder = StringBuilder()
        val data = generate()
        data.keys.forEachIndexed { index, key ->
            val values = data[key]!!
            if (index != 0) builder.append("\n\n\n\n")
            builder.append("/*--------auto generate <$key> start--------*/\n")
            builder.append(values.joinToString("\n\n") { it })
            builder.append("\n/*--------auto generate <$key> end--------*/\n")
        }
        return builder.toString()
    }

    fun generate(): Map<String, List<String>> {
        val result = mutableMapOf<String, List<String>>()
        result["basic"] = generateBasic()
        result["actions"] = NeutronActionGenerator(loader).generate()
        result["models"] = NeutronModelGenerator(loader.models).generate()
        return result
    }

    fun generateBasic(): List<String> {
        val result = mutableListOf<String>()
        result.add($$"declare function $bridge(data: string): Promise<string>")
        result.add($$"export interface Neutron {\n\t$action: <T>(action: string, method: string, ...args: object[]) => Promise<Response<T>>\n}")
        result.add("export interface ResponseInfo {\n\ttime: number\n}")
        result.add("export interface Response<T> {\n\tuuid: string\n\tinfo: ResponseInfo\n\tpayload: T\n}")
        result.add("const R4 = () => {\n\treturn (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1)\n}")
        result.add("const guid = () => {\n\treturn (R4() + \"-\" + R4() + \"-\" + R4() + \"-\" + R4() + \"-\" + R4())\n}")
        result.add(
            $$"""
class NeutronImpl implements Neutron {
    $action<T>(action: string, method: string, ...args: object[]): Promise<Response<T>> {
        return new Promise<Response<T>>(async (resolve, reject) => {
            try {
                const json = await $bridge(JSON.stringify({
                    uuid: guid(), action, method, args
                }))
                const response = JSON.parse(json)
                resolve(response)
            } catch (e) {
                reject(e)
            }
        })
    }
}
        """.trimIndent()
        )
        result.add("export interface INeutronActions {}")
        result.add("export const neutron: Neutron & INeutronActions = new NeutronImpl() as Neutron & INeutronActions")
        return result
    }

    fun generateScriptAndSave(file: File) {
        val script = generateScript()
        file.writeText(script)
    }
}