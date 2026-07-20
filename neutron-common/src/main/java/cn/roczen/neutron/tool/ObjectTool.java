package cn.roczen.neutron.tool;

import com.alibaba.fastjson2.JSON;
import lombok.SneakyThrows;

import java.util.function.Consumer;

public class ObjectTool {

    public static <T> T parseObject(String json, Class<T> clazz) {
        return JSON.parseObject(json, clazz);
    }

    public static String toJSONString(Object object) {
        return JSON.toJSONString(object);
    }

    public static String toJSONString(Object object, boolean sanitize) {
        var result = JSON.toJSONString(object);
        if (sanitize) {
            result = result.replace("<", "&lt;")
                    .replace(">", "&gt;");
        }
        return result;
    }

    public static <T> T clone(final T obj) {
        return  JSON.<T>parseObject(JSON.toJSONString(obj), obj.getClass());
    }


    public static void notNullThen(Object object, Consumer<Object> function) {
        if (object != null) {
            function.accept(object);
        }
    }

    public static <T> T nullInit(T t, T newValue) {
        if (t == null) t = newValue;
        return t;
    }

    public static void nullThen(Object object, Consumer<Object> function) {
        if (object == null) {
            function.accept(null);
        }
    }

    @SneakyThrows
    public static void nullThenThrow(Object object, Throwable throwable) {
        if (object == null) {
            throw throwable;
        }
    }
}
