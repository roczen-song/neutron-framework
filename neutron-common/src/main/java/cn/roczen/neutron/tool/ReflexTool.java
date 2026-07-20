package cn.roczen.neutron.tool;

import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.MethodParameter;

import java.lang.reflect.Method;

public class ReflexTool {
    private static final DefaultParameterNameDiscoverer parameterNameDiscoverer = new DefaultParameterNameDiscoverer();

    public static MethodParameter getParameterInfo(Method method, int index) {
        var methodParameter = new MethodParameter(method, index);
        methodParameter.initParameterNameDiscovery(parameterNameDiscoverer);
        return methodParameter;
    }

    public static String getParameterName(Method method, int index) {
        return getParameterInfo(method, index).getParameterName();
    }

    public static Object getField(Object target, String field) {
        try {
            var clazz = target.getClass();
            var fieldObj = clazz.getDeclaredField(field);
            fieldObj.setAccessible(true);
            return fieldObj.get(target);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
