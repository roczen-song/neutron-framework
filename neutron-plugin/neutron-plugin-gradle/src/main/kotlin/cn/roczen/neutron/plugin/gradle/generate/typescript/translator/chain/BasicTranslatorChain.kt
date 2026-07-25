package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain


import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import java.lang.reflect.Type;
import kotlin.jvm.java

class BasicTranslatorChain : ITranslatorChain {
    val  counterpart =  mutableMapOf<Class<*>, String>()

     init {
         addValueKeys("void", Void::class.java)
         addValueKeys("string", String::class.java, Char::class.java, Character::class.java)
         addValueKeys("boolean",  Boolean::class.java )
         addValueKeys("number", Byte::class.java, Short::class.java, Int::class.java, Integer::class.java,
             Long::class.java, Float::class.java, Double::class.java);
     }
     private fun addValueKeys(value:String,vararg keys:  Class<*>){
        counterpart.putAll(keys.map { it to value })
     }

    override fun translatable(clazz: Class<*>): Boolean {
       return counterpart.containsKey(clazz)
    }

    override fun translate(
        clazz: Class<*>,
        type: Type?
    ): TsTypeModel {
        return TsTypeModel(counterpart[clazz]!!, clazz, ParameterType.BASIC, this)
    }
}
