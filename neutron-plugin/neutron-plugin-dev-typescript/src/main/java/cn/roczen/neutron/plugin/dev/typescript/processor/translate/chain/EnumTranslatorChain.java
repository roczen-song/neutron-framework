package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

public class EnumTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return clazz.isEnum();
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        return TsTypeModel.builder().clazz(clazz).tsType(clazz.getSimpleName()).type(ParameterType.ENUM).build();
    }
}
