package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public class ObjectRequestArgParser implements IRequestArgParser{
    @Override
    public boolean support(Object source, Class<?> rawClass) {
        return rawClass.isInstance(source);
    }

    @Override
    public Object parse(Object source, Class<?> rawClass, Type genericType) {
        return source;
    }
}
