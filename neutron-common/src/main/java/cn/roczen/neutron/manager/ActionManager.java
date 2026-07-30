package cn.roczen.neutron.manager;

import cn.roczen.neutron.annotation.Action;

import java.rmi.NoSuchObjectException;
import java.util.LinkedHashMap;
import java.util.Map;

public class ActionManager implements IActionManager {
    protected final Map<String, Object> actions = new LinkedHashMap<>();


    @Override
    public Map<String, Object> actions() {
        return actions;
    }

    @Override
    public Object get(String string) throws NoSuchObjectException {
        if (string == null || string.isEmpty()) throw new NullPointerException("Action Name is Empty");
        if (!actions.containsKey(string)) throw new NoSuchObjectException("Action Not Found " + string);
        return actions.get(string);
    }

    public void register(String string, Object object) {
        actions.put(string, object);
    }

    public void register(Object object) {
        var annotations = object.getClass().getAnnotationsByType(Action.class);
        for (var annotation : annotations) {
            if (annotation == null || annotation.value() == null || annotation.value().isEmpty()) continue;
            this.register(annotation.value(), object);
        }
        this.register(object.getClass().getSimpleName(), object);
    }

}
