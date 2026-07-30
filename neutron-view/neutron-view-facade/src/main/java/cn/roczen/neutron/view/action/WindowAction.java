package cn.roczen.neutron.view.action;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.service.WindowMoveService;
import cn.roczen.neutron.view.window.IWebviewWindowControl;

@Action("window")
@SuppressWarnings("unused")
public class WindowAction {
    protected final WindowMoveService moveService = new WindowMoveService();

    public void moveStart(IWebviewWindowControl window, Point point) {
        moveService.moveStart(window,point);
    }
    public void resizeStart(IWebviewWindowControl window, Point point) {
        moveService.resizeStart(window,point);
    }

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
