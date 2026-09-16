package cn.roczen.neutron.view.dispatcher.parser;

import java.lang.reflect.Type;

public class NullRequestArgParser implements IRequestArgParser {
    @Override
    public Object parse(Object source, Class<?> rawClass, Type genericType) throws ParseException {
        if (source != null) throw new ParseException();
        return null;
    }
}
