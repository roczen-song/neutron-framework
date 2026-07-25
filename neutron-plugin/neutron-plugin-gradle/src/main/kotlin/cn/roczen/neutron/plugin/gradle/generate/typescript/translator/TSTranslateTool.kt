package cn.roczen.neutron.plugin.gradle.generate.typescript.translator


import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.ArrayTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.BasicTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.CollectionTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.DateTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.DefaultTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.EnumTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.MapTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.ObjectTranslatorChain
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.VoidTranslatorChain
import java.lang.reflect.Type


class TSTranslateTool {
    companion object {
        val translators = listOf(
            BasicTranslatorChain(), VoidTranslatorChain(), EnumTranslatorChain(),
            ArrayTranslatorChain(), CollectionTranslatorChain(), MapTranslatorChain(),
            DateTranslatorChain(),
            ObjectTranslatorChain()
        )
        val defaultTranslator = DefaultTranslatorChain()

        fun translateType(javaType: Class<*>): TsTypeModel {
            return translateType(javaType, null);
        }

        fun translateType(javaType: Class<*>, t: Type?): TsTypeModel {
            translators.forEach { translator ->
                if (!translator.translatable(javaType)) return@forEach
                return translator.translate(javaType, t)
            }
            return defaultTranslator.translate(javaType, t);
        }
    }
}
