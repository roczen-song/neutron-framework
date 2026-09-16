package cn.roczen.neutron.view.dispatcher.parser;

import cn.roczen.neutron.view.context.NeutronViewFacadeContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.type.TypeFactory;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;


public class CollectionRequestArgParser implements IRequestArgParser {
    @Override
    @SuppressWarnings("unchecked")
    public Object parse(Object source, Class<?> rawClass, Type genericType) throws ParseException {
        if (!Collection.class.isAssignableFrom(rawClass)) throw new ParseException();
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
