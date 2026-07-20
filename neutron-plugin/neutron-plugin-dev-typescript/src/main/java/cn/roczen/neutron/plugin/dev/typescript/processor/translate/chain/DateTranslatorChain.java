package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.Date;

public class DateTranslatorChain implements ITranslatorChain {
    @Override
    public boolean translatable(Class<?> clazz) {
        return clazz == Date.class || clazz == java.sql.Date.class || clazz == LocalDateTime.class;
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type type) {
        return TsTypeModel.builder().clazz(clazz).tsType(clazz.getSimpleName()).type(ParameterType.DATE).build();
    }
}
