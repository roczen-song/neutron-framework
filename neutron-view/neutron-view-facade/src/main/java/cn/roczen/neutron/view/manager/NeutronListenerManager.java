package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.view.event.*;
import cn.roczen.neutron.view.listener.*;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Slf4j
public class NeutronListenerManager {

    private static final NeutronListenerManager INSTANCE = new NeutronListenerManager();

    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock readLock = rwLock.readLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = rwLock.writeLock();

    private final Map<Class<? extends INeutronEvent>, List<INeutronListener<?>>> listenerMap = new HashMap<>();

    private NeutronListenerManager() {
        register(NeutronStartedEvent.class, new NeutronStartedListener());
        register(NeutronTerminatingEvent.class, new NeutronTerminatingListener());
        register(NeutronWindowMovedEvent.class, new NeutronWindowMovedListener());
        register(NeutronWindowResizedEvent.class, new NeutronWindowResizedListener());
        register(NeutronWebviewReadyEvent.class, new NeutronWebviewReadyListener());
    }

    @SuppressWarnings("unused")
    public static NeutronListenerManager getInstance() {
        return INSTANCE;
    }

    /**
     * 注册监听器
     *
     * @param eventClass 事件类型
     * @param listener   监听器
     */
    public void register(Class<? extends INeutronEvent> eventClass, INeutronListener<?> listener) {
        writeLock.lock();
        try {
            listenerMap.computeIfAbsent(eventClass, _ -> new ArrayList<>()).add(listener);
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 移除指定监听器
     */
    @SuppressWarnings("unused")
    public void unregister(Class<? extends INeutronEvent> eventClass, INeutronListener<?> listener) {
        writeLock.lock();
        try {
            List<INeutronListener<?>> list = listenerMap.get(eventClass);
            if (list != null) {
                list.remove(listener);
                if (list.isEmpty()) {
                    listenerMap.remove(eventClass);
                }
            }
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 清空某一类事件全部监听器
     */
    @SuppressWarnings("unused")
    public void clear(Class<? extends INeutronEvent> eventClass) {
        writeLock.lock();
        try {
            listenerMap.remove(eventClass);
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 分发事件，异常隔离：单个监听器异常不会打断其他监听器
     */
    @SuppressWarnings("unchecked")
    public <T extends INeutronEvent> void on(T event) {
        Class<?> eventCls = event.getClass();
        readLock.lock();
        List<INeutronListener<?>> snapshot;
        try {
            List<INeutronListener<?>> raw = listenerMap.get(eventCls);
            if (raw == null) {
                return;
            }
            snapshot = new ArrayList<>(raw);
        } finally {
            readLock.unlock();
        }
        snapshot.forEach(rawListener -> {
            try {
                INeutronListener<T> listener = (INeutronListener<T>) rawListener;
                listener.on(event);
            } catch (Throwable e) {
                log.error(e.getMessage(), e);
            }
        });
    }

    /**
     * 对外静态发布入口，保持原有API不变
     */
    public static <T extends INeutronEvent> void publish(T event) {
        INSTANCE.on(event);
    }

    /**
     * 获取该事件所有监听器的不可修改视图
     */
    @SuppressWarnings("unused")
    public List<INeutronListener<?>> getListeners(Class<? extends INeutronEvent> eventClass) {
        readLock.lock();
        try {
            List<INeutronListener<?>> list = listenerMap.get(eventClass);
            return list == null ? Collections.emptyList() : List.copyOf(list);
        } finally {
            readLock.unlock();
        }
    }
}