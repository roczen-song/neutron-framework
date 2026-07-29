package cn.roczen.neutron.view.listener.event;

import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NeutronWindowMovedEvent implements INeutronEvent{
    protected IWebviewWindow window;
    protected Point location;
}
