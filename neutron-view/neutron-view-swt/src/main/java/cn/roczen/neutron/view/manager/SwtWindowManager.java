package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.view.context.SwtWebViewContext;
import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.option.WindowOption;
import cn.roczen.neutron.view.window.IWebviewWindow;
import cn.roczen.neutron.view.window.SwtWindow;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.swt.widgets.Display;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Slf4j
public class SwtWindowManager implements IWindowManager {
    protected final Map<String, SwtWindow> windows = new ConcurrentHashMap<>();
    @Getter
    protected final Display display;
    protected final ActionDispatcher dispatcher;

    public SwtWindowManager(ActionDispatcher dispatcher) {
        this.dispatcher = dispatcher;
        display = SwtWebViewContext.getDisplay();
    }

    public void startUILoop() {
        while (!display.isDisposed()) {
            try {
                if (!display.readAndDispatch()) {
                    display.sleep();
                }
            } catch (Exception e) {
                if (display.isDisposed()) {
                    break;
                }
                log.error("Error in UI loop", e);
            }
        }
    }

    @Override
    public IWebviewWindow register(WindowOption option) {
        var window = new SwtWindow(this, dispatcher, option);
        window.getShell().addDisposeListener(_ -> unregister(window.uuid()));
        windows.put(window.uuid(), window);
        return window;
    }

    @Override
    public void unregister(String uuid) {
        var window = get(uuid);
        if (window != null && !window.getShell().isDisposed()) {
            window.dispose();
        }
        windows.remove(uuid);
        if (windows.isEmpty() && !display.isDisposed()) {
            display.dispose();
            System.exit(0);
        }
    }

    @Override
    public SwtWindow get(String uuid) {
        return windows.get(uuid);
    }


}
