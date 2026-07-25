package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel

import java.lang.reflect.Type;

class DefaultTranslatorChain : ITranslatorChain {

    override fun translatable(clazz: Class<*>): Boolean {
        return true
    }

    override fun translate(
        clazz: Class<*>,
        type: Type?
    ): TsTypeModel {
        return TsTypeModel(clazz.simpleName, clazz, ParameterType.OBJECT, this)
    }
}
