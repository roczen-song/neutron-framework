package cn.roczen.neutron.starter.listener;

import cn.roczen.neutron.view.manager.NeutronListenerManager;
import cn.roczen.neutron.view.event.NeutronTerminatingEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

@Slf4j
public class ApplicationTerminatingListener {

    public ApplicationTerminatingListener() {

    }

    @EventListener
    @SuppressWarnings("unused")
    public void onApplicationEvent(ContextClosedEvent event) {
        NeutronListenerManager.publish(new NeutronTerminatingEvent());
    }

}