package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TSTranslateTool;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;

public class CollectionTranslatorChain implements ITranslatorChain {

    @Override
    public boolean translatable(Class<?> clazz) {
        return Collection.class.isAssignableFrom(clazz);
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        if (type == null) {
            throw new RuntimeException("无法获取参数类型");
        }
        var types = ((ParameterizedType) type).getActualTypeArguments();
        var res = TSTranslateTool.translateType((Class<?>) types[0]);
        res.setTsType(res.getTsType() + "[]");
        return res;
    }
}
