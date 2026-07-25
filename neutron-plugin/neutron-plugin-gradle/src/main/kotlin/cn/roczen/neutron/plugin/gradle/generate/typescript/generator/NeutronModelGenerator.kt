package cn.roczen.neutron.plugin.gradle.generate.typescript.generator

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool

class NeutronModelGenerator(val models: List<Class<*>>) {

    fun generate(): List<String> {
        val result = mutableListOf<String>()
        models.forEach { clazz ->
            result.add(generate(clazz))
        }
        return result
    }

    fun generate(clazz: Class<*>): String {
        val tsTypeModel = TSTranslateTool.translateType(clazz)
        var result = if (tsTypeModel.type == ParameterType.ENUM) generateEnum(clazz, tsTypeModel)
        else generateInterface(clazz, tsTypeModel)
        result = "//generate from class : ${clazz.canonicalName}\n" + result
        return result
    }

    fun generateInterface(clazz: Class<*>, model: TsTypeModel): String {
        val result = StringBuilder()
        result.append("export interface ${model.name} {\n")
        clazz.declaredFields.forEach { field ->
            val fieldModel = TSTranslateTool.translateType(field.type, field.genericType)
            result.append("\t${field.name}: ")
            when (fieldModel.type) {
                ParameterType.ARRAY -> {
                    result.append(fieldModel.name)
                }

                ParameterType.MAP -> {
                    val key = TSTranslateTool.translateType(fieldModel.generics[0], field.genericType)
                    val value = TSTranslateTool.translateType(fieldModel.generics[1], field.genericType)
                    result.append("Record<${key.name},${value.name}>")
                }

                else -> {
                    result.append(fieldModel.name)
                }
            }
            result.append("\n")
        }
        result.append("}")
        return result.toString()
    }

    fun generateEnum(clazz: Class<*>, model: TsTypeModel): String {
        val result = StringBuilder()
        result.append("export type ${clazz.simpleName} = ")
        clazz.declaredFields.forEach {
            result.append("\"${it.name}\" | ")
        }
        result.delete(result.length - 3, result.length)
        return result.toString()
    }
}