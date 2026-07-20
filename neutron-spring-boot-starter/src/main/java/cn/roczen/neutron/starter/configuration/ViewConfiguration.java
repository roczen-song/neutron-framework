package cn.roczen.neutron.starter.configuration;

import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.manager.IWindowManager;
import cn.roczen.neutron.view.manager.SwtWindowManager;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ViewConfiguration {
    @Bean
    @ConditionalOnClass(name = "cn.roczen.neutron.view.manager.SwtWindowManager")
    public IWindowManager windowManager(ActionDispatcher actionDispatcher) {
        return new SwtWindowManager(actionDispatcher);
    }
}
