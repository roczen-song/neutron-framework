package cn.roczen.neutron.view.listener.event;

import cn.roczen.neutron.view.option.WindowOption;
import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NeutronWebviewReadyEvent implements INeutronEvent{
    protected IWebviewWindow window;
    protected WindowOption option;
}
