package cn.roczen.neutron.plugin.dev.typescript.configuration;


import cn.roczen.neutron.manager.IActionManager;
import cn.roczen.neutron.plugin.dev.typescript.listener.NeutronDevelopTypescriptApplicationStartedListener;
import cn.roczen.neutron.plugin.dev.typescript.properties.NeutronDevNodeAutoProperties;
import cn.roczen.neutron.plugin.dev.typescript.properties.NeutronDevTypescriptAutoProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;

@Slf4j
@Configuration
@EnableConfigurationProperties({NeutronDevTypescriptAutoProperties.class, NeutronDevNodeAutoProperties.class})
@ConditionalOnProperty(prefix = "neutron.dev.typescript", name = "status", havingValue = "enabled")
public class NeutronDevelopTypescriptAutoConfiguration {
    public NeutronDevelopTypescriptAutoConfiguration() {
        log.info("NeutronDevelopTypescriptAutoConfiguration");
    }

    @Bean
    public NeutronDevelopTypescriptApplicationStartedListener neutronDevelopTypescriptApplicationStartedListener(
            ApplicationContext context,@Autowired(required = false) IActionManager actionManager,
            NeutronDevTypescriptAutoProperties properties, NeutronDevNodeAutoProperties nodeAutoProperties,
            ResourceLoader loader) {
        return new NeutronDevelopTypescriptApplicationStartedListener(context, actionManager, properties, nodeAutoProperties, loader);
    }
}
