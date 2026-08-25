package cn.roczen.neutron.model;


import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@SuppressWarnings("unused")
public class Entry<K, V> {
    private K key;
    private V value;

    public K key() {
        return key;
    }

    public Entry<K, V> key(@NonNull K key) {
        this.key = key;
        return this;
    }

    public V value() {
        return value;
    }

    public Entry<K, V> value(@Nullable V value) {
        this.value = value;
        return this;
    }
}
