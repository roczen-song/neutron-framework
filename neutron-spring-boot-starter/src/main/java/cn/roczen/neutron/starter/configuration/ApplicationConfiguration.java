package cn.roczen.neutron.starter.configuration;

import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.starter.listener.ApplicationStartLastestListener;
import cn.roczen.neutron.starter.listener.ApplicationStartListener;
import cn.roczen.neutron.starter.listener.ApplicationTerminatingListener;
import cn.roczen.neutron.starter.properties.NeutronAutoProperties;
import cn.roczen.neutron.view.manager.IWindowManager;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public NeutronAutoProperties neutronAutoProperties() {
        return new NeutronAutoProperties();
    }

    @Bean
    public ApplicationStartListener applicationStartListener(ActionManager actionManager, ApplicationContext context) {
        return new ApplicationStartListener(actionManager, context);
    }

    @Bean
    public ApplicationStartLastestListener applicationStartLastestListener(IWindowManager windowManager,
                                                                           NeutronAutoProperties properties) {
        return new ApplicationStartLastestListener(windowManager, properties);
    }

    @Bean
    public ApplicationTerminatingListener applicationTerminatingListener() {
        return new ApplicationTerminatingListener();
    }
}
