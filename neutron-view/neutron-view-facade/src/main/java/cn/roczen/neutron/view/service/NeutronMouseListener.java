package cn.roczen.neutron.view.service;

import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.window.IWebviewWindowControl;
import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.mouse.NativeMouseEvent;
import com.github.kwhat.jnativehook.mouse.NativeMouseListener;
import com.github.kwhat.jnativehook.mouse.NativeMouseMotionListener;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NeutronMouseListener implements NativeMouseListener, NativeMouseMotionListener {
    private IWebviewWindowControl window;
    private Point offset;
    private Point startPoint;
    private final static NeutronMouseListener instance = new NeutronMouseListener();
    protected boolean isResize = false;

    public static NeutronMouseListener instance() {
        return instance;
    }

    @SneakyThrows
    private NeutronMouseListener() {
        GlobalScreen.registerNativeHook();
    }

    public static void start(IWebviewWindowControl window, Point point) {
        instance.window = window;
        instance.offset = point;
        var location = window.getLocation();
        var l = new Point(-1, -1);
        if (point.getX() > 0)
            l.setX(location.getX() + point.getX());
        if (point.getY() > 0)
            l.setY(location.getY() + point.getY());
        instance.startPoint = l;
        GlobalScreen.addNativeMouseListener(instance);
        GlobalScreen.addNativeMouseMotionListener(instance);
    }

    public static void moveStart(IWebviewWindowControl window, Point point) {
        instance().isResize = false;
        start(window, point);
    }

    public static void resizeStart(IWebviewWindowControl window, Point point) {
        instance().isResize = true;
        start(window, point);
    }

    @Override
    public void nativeMouseReleased(NativeMouseEvent nativeEvent) {
        if (isResize) {
            var point = nativeEvent.getPoint();
            if (startPoint.getX() > 0 || startPoint.getY() > 0) {
                var size = window.getSize();
                var location = window.getLocation();
                var dimension = new Dimension();
                dimension.setWidth(startPoint.getX() > 0 ? point.x - location.getX() : size.getWidth());
                dimension.setHeight(startPoint.getY() > 0 ? point.y - location.getY() : size.getHeight());
                window.setSize(dimension);
            }
        }
        GlobalScreen.removeNativeMouseMotionListener(instance);
        GlobalScreen.removeNativeMouseListener(instance);
    }

    @Override
    public void nativeMouseDragged(NativeMouseEvent nativeEvent) {
        if (isResize) return;
        var point = nativeEvent.getPoint();
        var location = new Point(point.x - offset.getX(), point.y - offset.getY());
        window.setLocation(location);
    }

    @SneakyThrows
    public void unregister() {
        GlobalScreen.unregisterNativeHook();
    }
}
