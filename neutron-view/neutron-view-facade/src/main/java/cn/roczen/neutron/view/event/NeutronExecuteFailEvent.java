package cn.roczen.neutron.view.event;

import cn.roczen.neutron.view.model.Request;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.lang.reflect.Method;

@Getter
@AllArgsConstructor
public class NeutronExecuteFailEvent implements INeutronEvent{
    protected Request request;
    protected Object action;
    protected Method method;
    protected Object[] args;
    protected Throwable e;
}
