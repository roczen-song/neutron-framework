package cn.roczen.neutron.view.window;

import cn.roczen.neutron.view.event.NeutronWebviewReadyEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import org.eclipse.swt.browser.ProgressAdapter;
import org.eclipse.swt.browser.ProgressEvent;

public class SwtWindowProgressAdapter extends ProgressAdapter {
    protected final SwtWindow window;

    public SwtWindowProgressAdapter(SwtWindow window) {
        this.window = window;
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
