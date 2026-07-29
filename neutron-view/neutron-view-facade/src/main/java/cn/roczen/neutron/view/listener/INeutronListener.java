package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.INeutronEvent;

public interface INeutronListener <T extends INeutronEvent>{
    void on(T event);
}
