package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.NeutronWebviewReadyEvent;
import cn.roczen.neutron.view.option.WindowOption;

public class NeutronWebviewReadyListener implements INeutronListener<NeutronWebviewReadyEvent>{
    @Override
    public void on(NeutronWebviewReadyEvent event) {
        var window = event.getWindow();
        var option = event.getOption();
        //        window.loadScriptFile("W:\\neutron-framework\\neutron-home\\neutron.js");
        if (option.getType() ==  WindowOption.WindowType.TITLELESS) {
            window.loadScriptFile("W:\\neutron-framework\\neutron-home\\neutron-titleless.js");
        }
//        window.loadScript(dispatcher.getActionCallScripts());
        window.execute("if(loaded&&(typeof loaded === 'function'))loaded()");
    }
}
