package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.NeutronWindowResizedEvent;
import cn.roczen.neutron.view.repository.NeutronRepository;

public class NeutronWindowResizedListener implements INeutronListener<NeutronWindowResizedEvent> {
    @Override
    public void on(NeutronWindowResizedEvent event) {
        NeutronRepository.instance().set("window." + event.getWindow().name() + ".size", event.getSize());
    }
}
