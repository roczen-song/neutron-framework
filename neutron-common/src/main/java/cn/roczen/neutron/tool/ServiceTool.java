package cn.roczen.neutron.tool;

import org.jspecify.annotations.NonNull;

import java.util.*;

public class ServiceTool {
    protected final static Map<Class<?>, Collection<?>> caches = new HashMap<>();
    protected final static Map<Class<?>, Object> cache = new HashMap<>();

    @SuppressWarnings({"unused", "unchecked"})
    public static <T> Collection<T> getServices(@NonNull Class<T> clazz) {
        if (caches.containsKey(clazz)) {
            return (Collection<T>) caches.get(clazz);
        }
        ServiceLoader<T> loader = ServiceLoader.load(clazz);
        List<T> list = new ArrayList<>();
        for (T provider : loader) {
            list.add(provider);
        }
        caches.put(clazz, list);
        return list;
    }

    public static <T> T getService(@NonNull Class<T> clazz) {
        if (cache.containsKey(clazz)) {
            return clazz.cast(cache.get(clazz));
        }
        ServiceLoader<T> loader = ServiceLoader.load(clazz);
        for (T provider : loader) {
            cache.put(clazz, provider);
            return provider;
        }
        throw new RuntimeException("No service provider found for " + clazz.getName());
    }
}
