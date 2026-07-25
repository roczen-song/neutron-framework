package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain


import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool
import java.lang.reflect.Type;

class ArrayTranslatorChain : ITranslatorChain {

    override fun translatable(clazz: Class<*>): Boolean {
        return clazz.isArray
    }

    override fun translate(
        clazz: Class<*>,
        type: Type?
    ): TsTypeModel {
        val componentType = clazz.componentType
        val res = TSTranslateTool.translateType(componentType)
        res.generics.add(componentType)
        res.name += "[]"
        val result = TsTypeModel(res.name, componentType, ParameterType.ARRAY,this)
        return result
    }
}
