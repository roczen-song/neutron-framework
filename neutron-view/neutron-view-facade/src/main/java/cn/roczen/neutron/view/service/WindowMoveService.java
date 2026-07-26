package cn.roczen.neutron.view.service;


import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.window.IWebviewWindowControl;

import java.util.HashMap;
import java.util.Map;

public class WindowMoveService  {
    protected Map<IWebviewWindowControl, Boolean> status = new HashMap<>();

    public void moveStart(IWebviewWindowControl window, Point point) {
        status.put(window, true);
        NeutronMouseListener.start(window, point);
    }


}
