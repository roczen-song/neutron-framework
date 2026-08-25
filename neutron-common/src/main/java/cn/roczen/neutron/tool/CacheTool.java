package cn.roczen.neutron.tool;

import jakarta.annotation.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class CacheTool {
    private static final ConcurrentHashMap<Object, ConcurrentHashMap<Object, Object>> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public static <K, V> V computeIfAbsent(@Nullable Object subject, @NonNull K key, @NonNull Function<K, V> mappingFunction) {
        ConcurrentHashMap<K, V> subMap = (ConcurrentHashMap<K, V>) cache.computeIfAbsent(getSubjectString(subject), _ -> new ConcurrentHashMap<>());
        return subMap.computeIfAbsent(key, mappingFunction);
    }

    @SuppressWarnings("unchecked")
    public static <K, V> Optional<V> get(@Nullable Object subject, @NonNull K key) {
        var subMap = (ConcurrentHashMap<K, V>) cache.get(getSubjectString(subject));
        if (subMap == null) return Optional.empty();
        return Optional.ofNullable(subMap.get(key));
    }

    private static String getSubjectString(@Nullable Object subject) {
        return subject == null ? "" : subject.toString();
    }
}
