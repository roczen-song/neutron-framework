package cn.roczen.neutron.starter.configuration;

import cn.roczen.neutron.action.NeutronAction;
import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.view.action.FileAction;
import cn.roczen.neutron.view.action.WindowAction;
import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ActionConfiguration {
    protected final ApplicationContext context;

    public ActionConfiguration(ApplicationContext context) {
        this.context = context;
    }

    @Bean
    public NeutronAction neutronAction() {
        return new NeutronAction();
    }

    @Bean
    public WindowAction windowAction() {
        return new WindowAction();
    }

    @Bean
    public FileAction fileAction() {
        return new FileAction();
    }

    @Bean
    public ActionManager actionManager() {
        var actionManager = new ActionManager();
        var actions = context.getBeansWithAnnotation(Action.class);
        actions.values().forEach(actionManager::register);
        return actionManager;
    }

    @Bean
    public ActionDispatcher actionDispatcher(ActionManager actionManager) {
        return new ActionDispatcher(actionManager, clazz -> {
            try {
                return context.getBean(clazz);
            } catch (NoSuchBeanDefinitionException e) {
                return null;
            }
        });
    }
}
