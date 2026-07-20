package cn.roczen.neutron.starter.listener;

import cn.roczen.neutron.starter.initializing.ViewInitializing;
import cn.roczen.neutron.starter.properties.NeutronAutoProperties;
import cn.roczen.neutron.view.manager.IWindowManager;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;

@Order(Integer.MAX_VALUE)
public class ApplicationStartLastestListener implements ApplicationRunner {
    protected final IWindowManager windowManager;
    protected final NeutronAutoProperties properties;

    public ApplicationStartLastestListener(IWindowManager windowManager,
                                            NeutronAutoProperties properties) {
        this.windowManager = windowManager;
        this.properties = properties;
    }

    @Override
    public void run(@NonNull ApplicationArguments args) throws Exception {
        var viewInitializing = new ViewInitializing(windowManager, properties);
        viewInitializing.init();
    }
}
