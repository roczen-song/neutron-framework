package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel

import java.lang.reflect.Type

 class ObjectTranslatorChain : ITranslatorChain {

     override fun translatable(clazz: Class<*>): Boolean {
         return clazz == Any::class.java
     }

     override fun translate(
         clazz: Class<*>,
         type: Type?
     ): TsTypeModel {
         return TsTypeModel("object", clazz, ParameterType.OBJECT, this)
     }
 }
