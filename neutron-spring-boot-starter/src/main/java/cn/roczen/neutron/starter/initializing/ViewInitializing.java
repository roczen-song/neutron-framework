package cn.roczen.neutron.starter.initializing;

import cn.roczen.neutron.model.Status;
import cn.roczen.neutron.starter.properties.NeutronAutoProperties;
import cn.roczen.neutron.view.manager.IWindowManager;
import cn.roczen.neutron.view.option.WindowOption;

public class ViewInitializing {
    protected final IWindowManager windowManager;
    protected final NeutronAutoProperties properties;

    public ViewInitializing(IWindowManager windowManager, NeutronAutoProperties properties) {
        this.windowManager = windowManager;
        this.properties = properties;
    }

    public void init() {
        if (properties.getWindow().getPrimary() != Status.ENABLED) return;
        var current = properties.getWindow().currentMode();
        var option = WindowOption.builder()
                .title(properties.getWindow().getTitle())
                .home(current.getHome())
                .dimension(properties.getWindow().getSize())
                .type(properties.getWindow().getType())
                .build();
        windowManager.register(option);
        windowManager.startUILoop();
    }


}
