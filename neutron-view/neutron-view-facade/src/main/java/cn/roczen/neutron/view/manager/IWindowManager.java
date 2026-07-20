package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.view.option.WindowOption;
import cn.roczen.neutron.view.window.IWebviewWindow;

public interface IWindowManager {
    IWebviewWindow register(WindowOption option);

    void unregister(String uuid);

    IWebviewWindow get(String uuid);

    void startUILoop();
}
