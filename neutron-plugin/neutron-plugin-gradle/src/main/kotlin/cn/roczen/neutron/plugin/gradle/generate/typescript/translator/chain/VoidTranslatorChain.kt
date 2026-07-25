package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import java.lang.reflect.Type;
import kotlin.jvm.java

class VoidTranslatorChain : ITranslatorChain {
    override fun translatable(clazz: Class<*>): Boolean {
        return (clazz.packageName == "java.lang" && clazz.name == "void") || clazz == Void::class.java || clazz == Unit::class.java
    }

    override fun translate(
        clazz: Class<*>, type: Type?
    ): TsTypeModel {
        return TsTypeModel("void", clazz, ParameterType.VOID, this)
    }
}
