package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TSTranslateTool;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

public class MapTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return Map.class.isAssignableFrom(clazz);
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        var res = TsTypeModel.builder().clazz(clazz).tsType("Map").type(ParameterType.MAP).build();
        var typeArguments = ((ParameterizedType) type).getActualTypeArguments();
        var tsTypeString = res.getTsType();
        tsTypeString += "<";
        TsTypeModel tsTypeModel1;
        if (typeArguments[0] instanceof ParameterizedType) {
            tsTypeModel1 = TSTranslateTool.translateType((Class<?>) ((ParameterizedType) typeArguments[0]).getRawType(), typeArguments[0]);
        } else {
            tsTypeModel1 = TSTranslateTool.translateType((Class<?>) typeArguments[0]);
        }
        tsTypeString += tsTypeModel1.getTsType();
        tsTypeString += ", ";
        TsTypeModel tsTypeModel2;
        if (typeArguments[1] instanceof ParameterizedType) {
            tsTypeModel2 = TSTranslateTool.translateType((Class<?>) ((ParameterizedType) typeArguments[1]).getRawType(), typeArguments[1]);
        } else {
            tsTypeModel2 = TSTranslateTool.translateType((Class<?>) typeArguments[1]);
        }
        tsTypeString += tsTypeModel2.getTsType();
        tsTypeString += ">";
        res.setTsType(tsTypeString);
        return res;
    }
}
