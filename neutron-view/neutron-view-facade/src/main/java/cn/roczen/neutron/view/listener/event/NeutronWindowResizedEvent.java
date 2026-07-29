package cn.roczen.neutron.view.listener.event;

import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NeutronWindowResizedEvent implements INeutronEvent{
    protected IWebviewWindow window;
    protected Dimension size;
}
