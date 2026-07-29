package cn.roczen.neutron.view.listener;

import cn.roczen.neutron.view.listener.event.NeutronTerminatingEvent;
import cn.roczen.neutron.view.repository.NeutronRepository;
import cn.roczen.neutron.view.service.NeutronMouseListener;

public class NeutronTerminatingListener implements INeutronListener<NeutronTerminatingEvent> {

    @Override
    public void on(NeutronTerminatingEvent event) {
        NeutronMouseListener.instance().unregister();
        NeutronRepository.instance().save();
    }
}
