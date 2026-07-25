package cn.roczen.neutron.view.window;


import cn.roczen.neutron.annotation.Autowiredable;
import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Point;

@Autowiredable
public interface IWebviewWindowControl {

    void minimize();

    void maximize(boolean maximized);

    boolean isMaximized();

    void close();

    Point getLocation();

    void setLocation(Point location);

    Dimension getSize();

    void setSize(Dimension size);
}
