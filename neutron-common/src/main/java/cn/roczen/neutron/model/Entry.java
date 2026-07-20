package cn.roczen.neutron.model;


public class Entry<K, V> {
    private K key;
    private V value;

    public K key() {
        return key;
    }

    public Entry<K, V> key(K key) {
        this.key = key;
        return this;
    }

    public V value() {
        return value;
    }

    public Entry<K, V> value(V value) {
        this.value = value;
        return this;
    }
}
