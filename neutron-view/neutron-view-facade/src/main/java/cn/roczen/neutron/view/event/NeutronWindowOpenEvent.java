package cn.roczen.neutron.view.event;

import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NeutronWindowOpenEvent implements INeutronEvent {
    protected IWebviewWindow window;
    protected String url;
    protected Boolean prevent;
}
