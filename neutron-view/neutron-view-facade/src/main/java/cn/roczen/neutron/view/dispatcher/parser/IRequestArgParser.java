package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public interface IRequestArgParser {
    Object parse(Object source, Class<?> rawClass, Type genericType) throws ParseException;
}
