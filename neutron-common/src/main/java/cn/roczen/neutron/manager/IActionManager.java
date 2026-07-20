package cn.roczen.neutron.manager;

import java.rmi.NoSuchObjectException;
import java.util.Map;

public interface IActionManager {

    Map<String, Object> actions();

    Object get(String string) throws NoSuchObjectException;

    void register(String string, Object object);

    void register(Object object);
}