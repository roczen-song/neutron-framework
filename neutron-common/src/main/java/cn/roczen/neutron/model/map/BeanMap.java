package cn.roczen.neutron.model.map;

import java.util.HashMap;

public class BeanMap extends HashMap<Class<?>, Object> {
    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> type) {
        var value = super.get(type);
        return (T) value;
    }

    public <T> void put(Class<T> type, T value) {
        super.put(type, value);
    }
}