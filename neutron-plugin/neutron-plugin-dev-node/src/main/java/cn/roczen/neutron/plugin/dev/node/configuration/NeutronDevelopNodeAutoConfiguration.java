package cn.roczen.neutron.plugin.dev.node.configuration;

import cn.roczen.neutron.plugin.dev.node.listener.NeutronDevelopNodeTerminatingListener;
import cn.roczen.neutron.plugin.dev.node.listener.NeutronDevelopNodeWindowBeforeCreateListener;
import cn.roczen.neutron.plugin.dev.node.properties.NeutronDevNodeAutoProperties;
import cn.roczen.neutron.starter.properties.NeutronAutoProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@EnableConfigurationProperties(NeutronDevNodeAutoProperties.class)
@ConditionalOnProperty(prefix = "neutron.dev.node", name = "status", havingValue = "enabled")
public class NeutronDevelopNodeAutoConfiguration {

    @Bean
    public NeutronDevelopNodeWindowBeforeCreateListener neutronDevelopNodeWindowBeforeCreateListener(
            NeutronDevNodeAutoProperties properties, @Autowired(required = false) NeutronAutoProperties neutronAutoProperties) {
        return new NeutronDevelopNodeWindowBeforeCreateListener(properties, neutronAutoProperties);
    }

    @Bean
    public NeutronDevelopNodeTerminatingListener neutronDevelopNodeTerminatingListener() {
        return new NeutronDevelopNodeTerminatingListener();
    }
}
