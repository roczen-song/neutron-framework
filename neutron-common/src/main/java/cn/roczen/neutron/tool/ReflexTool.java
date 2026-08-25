package cn.roczen.neutron.tool;

import org.jspecify.annotations.NonNull;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.MethodParameter;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class ReflexTool {
    private static final DefaultParameterNameDiscoverer parameterNameDiscoverer = new DefaultParameterNameDiscoverer();

    @SuppressWarnings("unchecked")
    public static <T> Class<T> getInterfaceGenericType(@NonNull Class<?> implClass, @NonNull Class<?> targetInterface) {
        Type[] genericInterfaces = implClass.getGenericInterfaces();
        for (Type type : genericInterfaces) {
            if (type instanceof ParameterizedType pt) {
                Type rawType = pt.getRawType();
                if (rawType == targetInterface) {
                    Type[] args = pt.getActualTypeArguments();
                    if (args.length > 0 && args[0] instanceof Class<?>) {
                        return (Class<T>) args[0];
                    }
                }
            }
        }
        throw new IllegalArgumentException("无法获取泛型类型：" + implClass.getName());
    }
    public static MethodParameter getParameterInfo(@NonNull Method method, int index) {
        var methodParameter = new MethodParameter(method, index);
        methodParameter.initParameterNameDiscovery(parameterNameDiscoverer);
        return methodParameter;
    }

    @SuppressWarnings("unused")
    public static String getParameterName(@NonNull Method method, int index) {
        return getParameterInfo(method, index).getParameterName();
    }

    @SuppressWarnings("unused")
    public static Object getField(@NonNull Object target, @NonNull String field) {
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
