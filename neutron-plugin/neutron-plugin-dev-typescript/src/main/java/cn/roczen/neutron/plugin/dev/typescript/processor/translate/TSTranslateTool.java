package cn.roczen.neutron.plugin.dev.typescript.processor.translate;

import cn.roczen.neutron.plugin.dev.typescript.processor.translate.chain.*;

import java.lang.reflect.Type;
import java.util.List;

public class TSTranslateTool {
    protected static final List<ITranslatorChain> translators = List.of(
            new BasicTranslatorChain(), new VoidTranslatorChain(), new EnumTranslatorChain(),
            new ArrayTranslatorChain(), new CollectionTranslatorChain(), new MapTranslatorChain(),
            new DateTranslatorChain(),
            new ObjectTranslatorChain()
    );
    protected static final DefaultTranslatorChain defaultTranslator = new DefaultTranslatorChain();

    public static TsTypeModel translateType(Class<?> javaType) {
        return translateType(javaType, null);
    }

    public static TsTypeModel translateType(Class<?> javaType, Type t) {
        for (var translator : translators) {
            if (!translator.translatable(javaType)) continue;
            return translator.translate(javaType, t);
        }
        return defaultTranslator.translate(javaType, t);
    }

}
