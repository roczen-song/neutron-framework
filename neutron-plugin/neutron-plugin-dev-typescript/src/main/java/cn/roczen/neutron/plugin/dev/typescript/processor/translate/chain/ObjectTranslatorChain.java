package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

public class ObjectTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return clazz == Object.class;
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        return TsTypeModel.builder().clazz(clazz).tsType("object").type(ParameterType.OBJECT).build();
    }
}
