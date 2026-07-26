package cn.roczen.neutron.plugin.gradle.generate.typescript.generator

import cn.roczen.neutron.plugin.gradle.generate.NeutronClassLoader
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool
import groovy.util.logging.Log4j
import org.gradle.internal.cc.base.logger
import java.lang.reflect.Method

@Log4j
class NeutronActionGenerator(val loader: NeutronClassLoader) {
    val actions: List<Class<*>> by lazy { loader.actions }
    fun generate(): List<String> {
        val result = mutableListOf<String>()
        result.add(generateActionEndpoint())
        actions.forEach {
            val builder = StringBuilder()
            builder.append("//generate from class : ${it.canonicalName}\n")
            val scripts = generate(it)
            builder.append("export interface ${it.simpleName} {\n")
            scripts.forEach { script ->
                builder.append("${script.replace("\n","\n\t")}\n")
            }
            builder.append("}")
            result.add(builder.toString())
        }
        return result
    }

    fun generateActionEndpoint(): String {
        val builder = StringBuilder()
        builder.append("export interface INeutronActions {\n")
        loader.actionAliases.forEach { (clazz, aliases) ->
            aliases.forEach { alias ->
                builder.append("\t${alias}: ${clazz.simpleName}\n")
            }
        }
        builder.append("}")
        return builder.toString()
    }

    fun generate(action: Class<*>): List<String> {
        val result = mutableListOf<String>()
        action.declaredMethods.forEach {
            result.add(generate(action, it))
        }
        return result
    }

    fun generate(action: Class<*>, method: Method): String {
        val builder = StringBuilder()
        logger.info("generating ${action.simpleName}.${method.name}")
        builder.append("//generate from method : ${action.canonicalName}.")
        builder.append("${method.name}(${method.parameters.joinToString(", ") { "${it.name} : ${it.type.canonicalName}" }})\n")
        builder.append(method.name).append(": (")
        val parameters = method.parameters.filter { !(loader.autowiredable as ArrayList<*>).contains(it.type) }
        parameters.forEachIndexed { index, parameter ->
            val parameterTsTypeModel = TSTranslateTool.translateType(
                parameter.type,
                method.genericParameterTypes[index]
            )
            builder.append(parameter.name).append(" : ").append(parameterTsTypeModel.name)
            if (index != parameters.size - 1) {
                builder.append(", ")
            }
        }
        val returnTsTypeModel = TSTranslateTool.translateType(method.returnType, method.genericReturnType)
        builder.append(") => Promise<Response<${returnTsTypeModel.name}>>")
        return builder.toString()
    }
}