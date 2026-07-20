package cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;

import java.lang.reflect.Type;

/***
 * Translator Interface
 */
public interface ITranslatorChain {
    boolean translatable(Class<?> clazz);

    TsTypeModel translate(Class<?> clazz, Type type);
}
