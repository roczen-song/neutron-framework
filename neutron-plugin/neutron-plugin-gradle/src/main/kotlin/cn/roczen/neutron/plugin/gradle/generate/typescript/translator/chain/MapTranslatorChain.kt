package cn.roczen.neutron.plugin.gradle.generate.typescript.translator.chain

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool

import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type

class MapTranslatorChain : ITranslatorChain {
    override fun translatable(clazz: Class<*>): Boolean {
        return Map::class.java.isAssignableFrom(clazz);
    }

    override fun translate(
        clazz: Class<*>, type: Type?
    ): TsTypeModel {
        val res = TsTypeModel("Map", clazz, ParameterType.MAP, this)
        val typeArguments = (type as ParameterizedType).actualTypeArguments
        var tsTypeString = res.name
        tsTypeString += "<";
        var keyModel: TsTypeModel;
        if (typeArguments[0] is ParameterizedType) {
            keyModel = TSTranslateTool.translateType(
                (typeArguments[0] as ParameterizedType).rawType as Class<*>, typeArguments[0]
            );
        } else {
            keyModel = TSTranslateTool.translateType(typeArguments[0] as Class<*>);
        }
        tsTypeString += keyModel.name
        tsTypeString += ", "
        var valueModel: TsTypeModel
        if (typeArguments[1] is ParameterizedType) {
            valueModel = TSTranslateTool.translateType(
                (typeArguments[1] as ParameterizedType).rawType as Class<*>, typeArguments[1]
            );
        } else {
            valueModel = TSTranslateTool.translateType(typeArguments[1] as Class<*>);
        }
        tsTypeString += valueModel.name
        tsTypeString += ">"
        res.name = tsTypeString
        typeArguments.forEach {
            if (it is ParameterizedType) {
                res.addGenerics(it.actualTypeArguments.toList() as List<Class<*>>)
            } else {
                res.addGeneric(it as Class<*>)
            }
        }
        return res;
    }
}
