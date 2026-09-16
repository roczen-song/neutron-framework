package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public class ObjectRequestArgParser implements IRequestArgParser {
    @Override
    public Object parse(Object source, Class<?> rawClass, Type genericType) throws ParseException {
        if (!rawClass.isInstance(source)) throw new ParseException();
        return source;
    }
}
