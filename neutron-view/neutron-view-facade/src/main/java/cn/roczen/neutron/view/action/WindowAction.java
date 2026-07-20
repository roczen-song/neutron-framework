package cn.roczen.neutron.view.action;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.view.window.IWebviewWindowControl;

@Action("window")
public class WindowAction {
    public void minimize(IWebviewWindowControl control) {
        control.minimize();
    }

    public void maximize(IWebviewWindowControl control, boolean maximized) {
        control.maximize(maximized);
    }

    public boolean isMaximized(IWebviewWindowControl control) {
        return control.isMaximized();
    }

    public void close(IWebviewWindowControl control) {
        control.close();
    }
}
