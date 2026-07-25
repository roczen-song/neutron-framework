package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain


import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import java.lang.reflect.Type

/***
 * Translator Interface
 */
interface ITranslatorChain {
    fun translatable(clazz:Class<*> ): Boolean

    fun translate(clazz:Class<*> ,type: Type?): TsTypeModel
}
