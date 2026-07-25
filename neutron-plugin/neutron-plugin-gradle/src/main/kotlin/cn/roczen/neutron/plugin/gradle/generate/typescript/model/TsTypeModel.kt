package cn.roczen.neutron.plugin.gradle.generate.typescript.model

import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain.ITranslatorChain

class TsTypeModel(
    var name: String, val clazz: Class<*>,
    val type: ParameterType = ParameterType.BASIC,
    var chain: Class<out ITranslatorChain>,
    val generics: MutableList<Class<*>> = mutableListOf()
) {
    constructor(
        name: String, clazz: Class<*>, type: ParameterType = ParameterType.BASIC,
        chain: ITranslatorChain, generics: MutableList<Class<*>> = mutableListOf()
    ) : this(name, clazz, type, chain::class.java, generics)

    fun addGenerics(generics: List<Class<*>>) {
        this.generics.addAll(generics)
    }
    fun addGeneric(generic: Class<*>) {
        generics.add(generic)
    }
}
