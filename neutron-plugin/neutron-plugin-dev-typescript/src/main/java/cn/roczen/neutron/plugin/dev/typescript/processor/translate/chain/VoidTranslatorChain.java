package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

public class VoidTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return clazz == void.class;
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        return TsTypeModel.builder().clazz(clazz).tsType("void").type(ParameterType.VOID).build();
    }
}
