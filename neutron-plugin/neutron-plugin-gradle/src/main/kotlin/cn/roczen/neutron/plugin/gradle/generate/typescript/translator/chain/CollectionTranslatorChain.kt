package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type

class CollectionTranslatorChain : ITranslatorChain {

    override fun translatable(clazz: Class<*>): Boolean {
        return Collection::class.java.isAssignableFrom(clazz)
    }

    override fun translate(
        clazz: Class<*>,
        type: Type?
    ): TsTypeModel {
        if (type == null) {
            throw RuntimeException("无法获取参数类型")
        }
        val parameterizedType = type as ParameterizedType
        val types = parameterizedType.actualTypeArguments
        val componentType = TSTranslateTool.translateType( types[0] as Class<*>)
        val res = TsTypeModel(componentType.name+"[]", componentType.clazz, ParameterType.ARRAY,this)
        return res
    }
}
