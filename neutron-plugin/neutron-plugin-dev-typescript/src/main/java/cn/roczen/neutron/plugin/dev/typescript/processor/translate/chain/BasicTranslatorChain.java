package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.model.map.NeutronMap;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

public class BasicTranslatorChain implements ITranslatorChain {
    protected static final NeutronMap<Class<?>, String> counterpart = new NeutronMap<>();

    static {
        counterpart.append(void.class, "void")
                .appendKeys("string", String.class, char.class, Character.class)
                .appendKeys("boolean", boolean.class, Boolean.class)
                .appendKeys("number", byte.class, Byte.class, short.class, Short.class, int.class, Integer.class, long.class, Long.class, float.class, Float.class, double.class, Double.class);
    }
    @Override
    public boolean translatable(Class<?> clazz) {
        return counterpart.containsKey(clazz);
    }

    @Override
    public TsTypeModel translate(Class<?> clazz, Type t) {
        return TsTypeModel.builder().clazz(clazz).tsType(counterpart.get(clazz)).type(ParameterType.BASIC).build();
    }
}
