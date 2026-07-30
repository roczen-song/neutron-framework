package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.view.listener.*;
import cn.roczen.neutron.view.listener.event.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NeutronListenerManager {
    protected static final NeutronListenerManager instance = new NeutronListenerManager();
    protected final Map<Class<? extends INeutronEvent>, List<INeutronListener<? extends INeutronEvent>>> map = new HashMap<>();

    static {
        instance.register(NeutronStartedEvent.class, new NeutronStartedListener());
        instance.register(NeutronTerminatingEvent.class, new NeutronTerminatingListener());
        instance.register(NeutronWindowMovedEvent.class, new NeutronWindowMovedListener());
        instance.register(NeutronWindowResizedEvent.class, new NeutronWindowResizedListener());
        instance.register(NeutronWebviewReadyEvent.class,new NeutronWebviewReadyListener());
    }

    public void register(Class<? extends INeutronEvent> eventClass, INeutronListener<? extends INeutronEvent> listener) {
        map.computeIfAbsent(eventClass, _ -> new ArrayList<>()).add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T extends INeutronEvent> void on(T event) {
        List<INeutronListener<? extends INeutronEvent>> listeners = map.get(event.getClass());
        if (listeners == null) return;
        listeners.forEach(listener -> ((INeutronListener<T>) listener).on(event));
    }

    public static <T extends INeutronEvent> void publish(T event) {
        instance.on(event);
    }
}
