package cn.roczen.neutron.view.dispatcher.parser;

import cn.roczen.neutron.view.context.NeutronViewFacadeContext;

import java.lang.reflect.Type;


public class DefaultRequestArgParser implements IRequestArgParser{
    @Override
    public boolean support(Object source, Class<?> rawClass) {
        return true;
    }

    @Override
    public Object parse(Object source, Class<?> rawClass, Type genericType) {
        return NeutronViewFacadeContext.getMapper().convertValue(source, rawClass);
    }
}
