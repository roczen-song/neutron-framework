package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import java.lang.reflect.Type
import java.time.LocalDateTime

import java.util.Date
import kotlin.jvm.java

class DateTranslatorChain : ITranslatorChain {

    override fun translatable(clazz: Class<*>): Boolean {
        return clazz == Date::class.java || clazz == java.sql.Date::class.java || clazz == LocalDateTime::class.java
    }

    override fun translate(
        clazz: Class<*>,
        type: Type?
    ): TsTypeModel {
        return TsTypeModel(clazz.getSimpleName(),clazz, ParameterType.DATE, this)
    }
}
