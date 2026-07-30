package cn.roczen.neutron.view.window;

import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.listener.event.NeutronWebviewReadyEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import org.eclipse.swt.browser.ProgressAdapter;
import org.eclipse.swt.browser.ProgressEvent;

public class SwtWindowProgressAdapter extends ProgressAdapter {
    protected final SwtWindow window;
    protected final ActionDispatcher dispatcher;

    public SwtWindowProgressAdapter(SwtWindow window, ActionDispatcher dispatcher) {
        this.window = window;
        this.dispatcher = dispatcher;
    }

    @Override
    public void changed(ProgressEvent event) {
        super.changed(event);
    }

    @Override
    public void completed(ProgressEvent event) {
        NeutronListenerManager.publish(new NeutronWebviewReadyEvent(window,window.option));
    }

}
