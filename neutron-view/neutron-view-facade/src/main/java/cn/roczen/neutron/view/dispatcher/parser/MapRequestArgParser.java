package cn.roczen.neutron.view.dispatcher.parser;

import cn.roczen.neutron.view.context.NeutronViewFacadeContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.type.TypeFactory;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;


public class MapRequestArgParser implements IRequestArgParser {
    @Override
    @SuppressWarnings("unchecked")
    public Object parse(Object source, Class<?> rawClass, Type genericType) throws ParseException {
        if (!Map.class.isAssignableFrom(rawClass)) throw new ParseException();
        JavaType javaType;
        TypeFactory typeFactory = NeutronViewFacadeContext.getTypeFactory();
        if (genericType instanceof ParameterizedType) {
            javaType = typeFactory.constructType(genericType);
        } else {
            javaType = typeFactory.constructMapType(
                    (Class<? extends Map<Object, Object>>) rawClass, Object.class, Object.class
            );
        }
        return NeutronViewFacadeContext.getMapper().convertValue(source, javaType);
    }
}
