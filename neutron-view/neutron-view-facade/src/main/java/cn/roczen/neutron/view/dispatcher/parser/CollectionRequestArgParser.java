package cn.roczen.neutron.view.dispatcher.parser;

import cn.roczen.neutron.view.context.NeutronViewFacadeContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.type.TypeFactory;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;


public class CollectionRequestArgParser implements IRequestArgParser {
    @Override
    public boolean support(Object source, Class<?> rawClass) {
        return Collection.class.isAssignableFrom(rawClass);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Object parse(Object source, Class<?> rawClass, Type genericType) {
        JavaType javaType;
        TypeFactory typeFactory = NeutronViewFacadeContext.getTypeFactory();
        if (genericType instanceof ParameterizedType) {
            javaType = typeFactory.constructType(genericType);
        } else {
            javaType = typeFactory.constructCollectionType(
                    (Class<? extends Collection<Object>>) rawClass, Object.class
            );
        }
        return NeutronViewFacadeContext.getMapper().convertValue(source, javaType);
    }
}
