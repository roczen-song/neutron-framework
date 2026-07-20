package cn.roczen.neutron.view.model;

import cn.roczen.neutron.view.window.IWebviewWindow;
import cn.roczen.neutron.view.window.IWebviewWindowControl;
import cn.roczen.neutron.view.window.IWebviewWindowOperation;
import lombok.Getter;

@Getter
public enum AutowiredType {
    IWebviewWindow(IWebviewWindow.class),
    IWebviewWindowControl(IWebviewWindowControl.class, IWebviewWindow.class),
    IWebviewWindowOperation(IWebviewWindowOperation.class, IWebviewWindow.class),
    Request(Request.class);
    private final Class<?> clazz;
    private final Class<?> support;

    AutowiredType(Class<?> clazz, Class<?> support) {
        this.clazz = clazz;
        this.support = support;
    }

    AutowiredType(Class<?> clazz) {
        this.clazz = clazz;
        this.support = clazz;
    }
}
