package cn.roczen.neutron.view.service;


import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.window.IWebviewWindowControl;

public class WindowMoveService  {

    public void moveStart(IWebviewWindowControl window, Point point) {
        NeutronMouseListener.moveStart(window, point);
    }

    public void resizeStart(IWebviewWindowControl window, Point point) {
        NeutronMouseListener.resizeStart(window, point);
    }

}
