package cn.roczen.neutron.tool;

import jakarta.annotation.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class CacheTool {
    private static final ConcurrentHashMap<Object, ConcurrentHashMap<Object, Object>> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public static <K, V> V computeIfAbsent(@Nullable Object subject, @NonNull K key, @NonNull Function<K, V> mappingFunction) {
        var s = subject == null ? "" : subject.toString();
        ConcurrentHashMap<K, V> subMap = (ConcurrentHashMap<K, V>) cache.computeIfAbsent(s, _ -> new ConcurrentHashMap<>());
        return subMap.computeIfAbsent(key, mappingFunction);
    }
}
