package cn.roczen.neutron.starter.listener;

import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.starter.initializing.ActionInitializing;
import cn.roczen.neutron.view.listener.event.NeutronStartedEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.Order;

@Order(1)
public class ApplicationStartListener implements ApplicationRunner {
    protected final ApplicationContext context;
    protected final ActionManager actionManager;

    public ApplicationStartListener(ActionManager actionManager,
                                    ApplicationContext context) {
        this.actionManager = actionManager;
        this.context = context;
    }

    @Override
    public void run(@NonNull ApplicationArguments args) {
        var actionInitializing = new ActionInitializing(actionManager, context);
        actionInitializing.registerActionHandles();
        NeutronListenerManager.publish(new NeutronStartedEvent());
    }
}
