package cn.roczen.neutron.view.event;

import cn.roczen.neutron.view.model.Request;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NeutronExecuteEvent implements INeutronEvent {
    protected Request request;
}
