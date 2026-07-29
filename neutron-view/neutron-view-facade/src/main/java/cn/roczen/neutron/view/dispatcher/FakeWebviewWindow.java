package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.view.model.Margin;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.window.IWebviewWindow;

public class FakeWebviewWindow implements IWebviewWindow {
    @Override
    public String uuid() {
        return "";
    }

    @Override
    public String name() {
        return "";
    }

    @Override
    public void load(String url) {

    }

    @Override
    public void execute(String script) {

    }

    @Override
    public void show() {

    }

    @Override
    public void send(String s) {

    }

    @Override
    public Margin getMargin() {
        return null;
    }

    @Override
    public Point getLocation() {
        return null;
    }

    @Override
    public void dispose() {

    }
}
