package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.NeutronWindowMovedEvent;
import cn.roczen.neutron.view.repository.NeutronRepository;

public class NeutronWindowMovedListener implements INeutronListener<NeutronWindowMovedEvent> {
    @Override
    public void on(NeutronWindowMovedEvent event) {
        NeutronRepository.instance().set("window." + event.getWindow().name() + ".location", event.getLocation());
    }
}
