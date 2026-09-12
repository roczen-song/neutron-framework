package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public interface IRequestArgParser {
    boolean support(Object source, Class<?> rawClass);

    Object parse(Object source, Class<?> rawClass, Type genericType);
}
