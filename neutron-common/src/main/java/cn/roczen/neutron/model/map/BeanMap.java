package cn.roczen.neutron.model.map;

import org.jspecify.annotations.NonNull;

import java.util.HashMap;

@SuppressWarnings("unused")
public class BeanMap extends HashMap<Class<?>, Object> {
    @SuppressWarnings("unchecked")
    public <T> T get(@NonNull Class<T> type) {
        var value = super.get(type);
        return (T) value;
    }

    @SuppressWarnings("unused")
    public <T> void put(@NonNull Class<T> type, @NonNull T value) {
        super.put(type, value);
    }
}