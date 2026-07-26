package cn.roczen.neutron.view.service;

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
    private final static NeutronMouseListener instance = new NeutronMouseListener();

    @SneakyThrows
    private NeutronMouseListener() {
        GlobalScreen.registerNativeHook();
    }

    public static void start(IWebviewWindowControl window, Point point) {
        instance.window = window;
        instance.offset = point;
        GlobalScreen.addNativeMouseListener(instance);
        GlobalScreen.addNativeMouseMotionListener(instance);
    }

    @Override
    public void nativeMouseReleased(NativeMouseEvent nativeEvent) {
        GlobalScreen.removeNativeMouseMotionListener(instance);
        GlobalScreen.removeNativeMouseListener(instance);
    }

    @Override
    public void nativeMouseDragged(NativeMouseEvent nativeEvent) {
        var point = nativeEvent.getPoint();
        var location = new Point(point.x - offset.getX(), point.y - offset.getY());
        window.setLocation(location);
    }

    @SneakyThrows
    public void unregister() {
        GlobalScreen.unregisterNativeHook();
    }
}
