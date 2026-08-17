package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.tool.ReflexTool;
import cn.roczen.neutron.tool.ServiceTool;
import cn.roczen.neutron.view.event.INeutronEvent;
import cn.roczen.neutron.view.listener.*;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Slf4j
public class NeutronListenerManager {

    private static final NeutronListenerManager INSTANCE = new NeutronListenerManager();

    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock readLock = rwLock.readLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = rwLock.writeLock();

    private final List<EventInfo> events = new ArrayList<>();

    protected record EventInfo(Class<? extends INeutronEvent> event, List<INeutronListener<?>> listeners) {
        protected EventInfo {
            if (listeners == null) listeners = new ArrayList<>();
        }
    }

    private NeutronListenerManager() {
        ServiceTool.getServices(INeutronListener.class).forEach(this::register);
    }

    @SuppressWarnings("unused")
    public static NeutronListenerManager getInstance() {
        return INSTANCE;
    }

    public void register(INeutronListener<?> listener) {
        var eventClass = ReflexTool.<INeutronEvent>getInterfaceGenericType(listener.getClass(), INeutronListener.class);
        register(eventClass, listener);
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
            var optional = events.stream().filter(it -> eventClass == it.event).findFirst();
            if (optional.isPresent()) {
                optional.get().listeners().add(listener);
            } else {
                var info = new EventInfo(eventClass, new ArrayList<>());
                info.listeners().add(listener);
                events.add(info);
            }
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
            events.stream().filter(it -> eventClass == it.event)
                    .forEach(it -> it.listeners.remove(listener));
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
            events.removeIf(it -> eventClass == it.event);
        } finally {
            writeLock.unlock();
        }
    }

    /**
     * 分发事件，异常隔离：单个监听器异常不会打断其他监听器
     */
    @SuppressWarnings("unchecked")
    public <T extends INeutronEvent> int on(T event) {
        AtomicInteger count = new AtomicInteger();
        readLock.lock();
        List<INeutronListener<?>> snapshot = new ArrayList<>();
        try {
            events.stream().filter(it -> it.event.isInstance(event))
                    .map(it -> it.listeners).forEach(snapshot::addAll);
        } finally {
            readLock.unlock();
        }
        snapshot.forEach(rawListener -> {
            try {
                INeutronListener<T> listener = (INeutronListener<T>) rawListener;
                listener.on(event);
            } catch (Throwable e) {
                log.error(e.getMessage(), e);
            } finally {
                count.getAndIncrement();
            }
        });
        return count.get();
    }

    /**
     * 对外静态发布入口，保持原有API不变
     */
    public static <T extends INeutronEvent> int publish(T event) {
        return INSTANCE.on(event);
    }

    /**
     * 获取该事件所有监听器的不可修改视图
     */
    @SuppressWarnings("unused")
    public List<INeutronListener<?>> getListeners(Class<? extends INeutronEvent> eventClass) {
        readLock.lock();
        try {
            List<INeutronListener<?>> list = new ArrayList<>();
            events.stream().filter(it -> eventClass == it.event)
                    .map(it -> it.listeners).forEach(list::addAll);
            return List.copyOf(list);
        } finally {
            readLock.unlock();
        }
    }
}