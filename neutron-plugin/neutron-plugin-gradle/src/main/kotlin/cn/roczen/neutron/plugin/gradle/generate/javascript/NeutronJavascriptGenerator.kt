package cn.roczen.neutron.plugin.gradle.generate.javascript

import cn.roczen.neutron.plugin.gradle.generate.NeutronClassLoader
import java.io.File
import java.lang.reflect.Method

class NeutronJavascriptGenerator {
    private val loader: NeutronClassLoader = NeutronClassLoader.get()
    fun generate(): Map<String, List<String>> {
        val map = mutableMapOf<String, List<String>>()
        loader.actionAliases.forEach { (clazz, aliases) ->
            val scripts = generate(aliases.last(), clazz)
            aliases.forEach { alias ->
                map[alias] = scripts
            }
        }
        return map
    }

    fun generate(alias: String, action: Class<*>): List<String> {
        val result = mutableListOf<String>()
        action.declaredMethods.forEach { method ->
            result.add(generate(alias, method))
        }
        return result
    }

    fun generate(alias: String, method: Method): String {
        val builder = StringBuilder()
        val parameterString = method.parameters.filter { parameter ->
            !loader.autowiredable.contains(parameter.type)
        }.joinToString(", ") { parameter -> parameter.name }
        builder.append("${method.name}: function ($parameterString) {")
        builder.append($$"\n\treturn neutron.$action(\"$${alias}\", \"$${method.name}\",$$parameterString)\n}")
        return builder.toString()
    }

    fun generateScriptAndSave(file: File) {
        val script = generateScript()
        file.writeText(script)
    }

    fun generateScript(): String {
        val builder = StringBuilder()
        builder.append("var neutronApi = {\n")
        val map = generate()
        map.keys.forEachIndexed { index, alias ->
            val scripts = map[alias]!!
            builder.append("\t$alias: {\n")
            scripts.forEach { script ->
                builder.append("\t\t${script.replace("\n", "\n\t\t")},\n")
            }
            builder.append("\t}")
            if (index != map.keys.size - 1)
                builder.append(",")
            builder.append("\n")
        }
        builder.append("}\n")
        builder.append("window.neutron = neutronApi\nexport default neutronApi")
        return builder.toString()
    }
}