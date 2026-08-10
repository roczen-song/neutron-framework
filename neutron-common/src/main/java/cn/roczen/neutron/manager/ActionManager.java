package cn.roczen.neutron.manager;

import cn.roczen.neutron.annotation.Action;

import java.rmi.NoSuchObjectException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ActionManager implements IActionManager {
    protected final Map<String, Object> actions = new LinkedHashMap<>();
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock readLock = rwLock.readLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = rwLock.writeLock();

    @Override
    public Map<String, Object> actions() {
        readLock.lock();
        try {
            return Collections.unmodifiableMap(new LinkedHashMap<>(actions));
        } finally {
            readLock.unlock();
        }
    }

    @Override
    public Object get(String actionName) throws NoSuchObjectException {
        if (actionName == null || actionName.isBlank()) {
            throw new IllegalArgumentException("Action Name Must Not Be Null Or Empty");
        }
        readLock.lock();
        try {
            if (!actions.containsKey(actionName)) {
                throw new NoSuchObjectException("Action Not Found " + actionName);
            }
            return actions.get(actionName);
        } finally {
            readLock.unlock();
        }
    }

    /**
     * 手动指定名称注册action
     *
     * @param actionName action名称
     * @param object     action实例
     */
    public void register(String actionName, Object object) {
        if (actionName == null || actionName.isBlank()) {
            throw new IllegalArgumentException("Action Name Must Not Be Null Or Blank");
        }
        if (object == null) {
            throw new IllegalArgumentException("Action Instance Must Not Be Null");
        }
        writeLock.lock();
        try {
            actions.put(actionName, object);
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 通过@Action注解自动注册；
     * 注解value为空时，不再强制注册类简单名；如需类名别名可在注解配置
     */
    public void register(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("Action Instance Must Not Be Null");
        }
        Class<?> clazz = object.getClass();
        var annotations = clazz.getAnnotationsByType(Action.class);

        writeLock.lock();
        try {
            for (var annotation : annotations) {
                String value = annotation.value();
                if (value == null || value.isBlank()) continue;
                actions.put(value, object);
            }
            actions.put(clazz.getSimpleName(), object);

        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 注销指定action，窗口销毁时调用，防止内存泄漏
     */
    @SuppressWarnings("unused")
    public void unregister(String actionName) {
        if (actionName == null || actionName.isBlank()) {
            return;
        }
        writeLock.lock();
        try {
            actions.remove(actionName);
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 清空全部注册的action
     */
    @SuppressWarnings("unused")
    public void clear() {
        writeLock.lock();
        try {
            actions.clear();
        } finally {
            writeLock.unlock();
        }
    }
}