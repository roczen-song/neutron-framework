package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TSTranslateTool;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

public class ArrayTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return clazz.isArray();
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        var componentType = clazz.getComponentType();
        var res = TSTranslateTool.translateType(componentType);
        res.setTsType(res.getTsType() + "[]");
        return res;
    }
}
