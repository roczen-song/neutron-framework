package cn.roczen.neutron.view.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.lang.reflect.Method;

@Getter
@AllArgsConstructor
public class NeutronExecutedEvent implements INeutronEvent {
    protected Object action;
    protected Method method;
    protected Object[] args;
    protected Object result;
}
