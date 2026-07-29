package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.NeutronStartedEvent;
import cn.roczen.neutron.view.repository.NeutronRepository;

public class NeutronStartedListener implements INeutronListener<NeutronStartedEvent> {
    @Override
    public void on(NeutronStartedEvent event) {
        NeutronRepository.instance().load();
    }
}
