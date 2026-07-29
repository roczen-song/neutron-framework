package cn.roczen.neutron.view.window;

import cn.roczen.neutron.annotation.Autowiredable;
import cn.roczen.neutron.view.model.Margin;
import cn.roczen.neutron.view.model.Point;

@Autowiredable
public interface IWebviewWindow {

    String uuid();

    String name();

    void load(String url);

    void execute(String script);

    void show();

    void send(String s);

    Margin getMargin();

    Point getLocation();

    void dispose();
}
