package cn.roczen.neutron.tool;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class CacheTool {
    private static final ConcurrentHashMap<Object, ConcurrentHashMap<Object, Object>> cache = new ConcurrentHashMap<>();

    public static <K, V> V computeIfAbsent(Object subject, K key, Function<K, V> mappingFunction) {
        ConcurrentHashMap<Object, Object> rawMap = cache.computeIfAbsent(subject, k -> new ConcurrentHashMap<>());
        @SuppressWarnings("unchecked")
        ConcurrentHashMap<K, V> map = (ConcurrentHashMap<K, V>) rawMap;
        return map.computeIfAbsent(key, mappingFunction);
    }
}
