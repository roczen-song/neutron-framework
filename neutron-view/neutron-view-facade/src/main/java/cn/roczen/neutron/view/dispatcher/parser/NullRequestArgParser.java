package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public class NullRequestArgParser implements IRequestArgParser {
    @Override
    public boolean support(Object source, Class<?> rawClass) {
        return source == null;
    }

    @Override
    public Object parse(Object source, Class<?> rawClass, Type genericType) {
        return null;
    }
}
