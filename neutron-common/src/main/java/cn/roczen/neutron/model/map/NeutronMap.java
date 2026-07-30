package cn.roczen.neutron.model.map;

import cn.roczen.neutron.functional.Executor;
import org.jspecify.annotations.NonNull;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


@SuppressWarnings("unused")
public class NeutronMap<K, V> implements Map<K, V> {

    protected final HashMap<K, V> map = new HashMap<>();

    public NeutronMap<K, V> append(K key, V value) {
        this.put(key, value);
        return this;
    }

    @SafeVarargs
    public final NeutronMap<K, V> appendKeys(V value, K... keys) {
        for (K k : keys) {
            this.put(k, value);
        }
        return this;
    }

    @SafeVarargs
    public final NeutronMap<K, V> appendValues(K key, V... values) {
        for (V v : values) {
            this.put(key, v);
        }
        return this;
    }

    public void ifPresentThen(K key, Executor executor) {
        if (this.containsKey(key)) {
            executor.execute();
        }
    }

    public void ifEmptyThen(K key, Executor executor) {
        if (!this.containsKey(key)) {
            executor.execute();
        }
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return map.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return map.containsValue(value);
    }

    @Override
    public V get(Object key) {
        return map.get(key);
    }

    @Override
    public V put(K key, V value) {
        return map.put(key, value);
    }

    @Override
    public V remove(Object key) {
        return map.remove(key);
    }

    @Override
    public void putAll(@NonNull Map<? extends K, ? extends V> m) {
        map.putAll(m);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @NonNull
    @Override
    public Set<K> keySet() {
        return map.keySet();
    }

    @NonNull
    @Override
    public  Collection<V> values() {
        return map.values();
    }

    @NonNull
    @Override
    public Set<Entry<K, V>> entrySet() {
        return map.entrySet();
    }
}
