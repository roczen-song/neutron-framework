package cn.roczen.neutron.plugin.gradle.generate.javascript

import cn.roczen.neutron.plugin.gradle.generate.NeutronClassLoader
import org.gradle.api.internal.lambdas.SerializableLambdas.action
import org.gradle.api.problems.internal.GradleCoreProblemGroup.scripts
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
        builder.append("${method.name}: function (")
        method.parameters.forEachIndexed { index, parameter ->
            if (index > 0) builder.append(", ")
            builder.append(parameter.name)
        }
        builder.append(") {")
        builder.append($$"\n\treturn neutron.$action(\"$${alias}\", \"$${method.name}\"")
        method.parameters.forEach { parameter ->
            builder.append(", ")
            builder.append(parameter.name)
        }
        builder.append(")\n}")
        return builder.toString()
    }

    fun generateScriptAndSave(file: File) {
        val script = generateScript()
        file.writeText(script)
    }

    fun generateScript(): String {
        val builder = StringBuilder()
        val map = generate()
        map.forEach { (alias, scripts) ->
            builder.append("neutron.$alias = {\n")
            scripts.forEach { script ->
                builder.append("\t${script.replace("\n", "\n\t")},\n")
            }
            builder.append("}\n")
        }
        return builder.toString()
    }
}