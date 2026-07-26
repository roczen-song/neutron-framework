package cn.roczen.neutron.view.window;

import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.option.WindowOption;
import org.eclipse.swt.browser.ProgressAdapter;
import org.eclipse.swt.browser.ProgressEvent;

public class SwtWindowProgressAdapter extends ProgressAdapter {
    protected SwtWindow window;
    protected ActionDispatcher dispatcher;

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
        super.completed(event);
//        window.loadScriptFile("W:\\neutron-framework\\neutron-home\\neutron.js");
        if (window.option.getType() ==  WindowOption.WindowType.TITLELESS) {
            window.loadScriptFile("W:\\neutron-framework\\neutron-home\\neutron-titleless.js");
        }
//        window.loadScript(dispatcher.getActionCallScripts());
        window.execute("if(loaded&&(typeof loaded === 'function'))loaded()");
    }

}
