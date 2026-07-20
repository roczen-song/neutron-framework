package cn.roczen.neutron.starter.initializing;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.manager.ActionManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.yaml.snakeyaml.constructor.DuplicateKeyException;

@Slf4j
public class ActionInitializing {
    private final ApplicationContext applicationContext;
    private final ActionManager actionManager;

    public ActionInitializing(ActionManager actionManager, ApplicationContext applicationContext) {
        this.actionManager = actionManager;
        this.applicationContext = applicationContext;
    }

    public void registerActionHandles() {
        // 获取应用上下文中所有标记了Action注解的Bean,遍历每个Bean，执行注册操作
        var actions = applicationContext.getBeansWithAnnotation(Action.class);
        actions.forEach((key, action) -> {
            try {
                try {
                    actionManager.register(action);
                } catch (DuplicateKeyException e) {
                    log.error("Failed to register action for bean [{}]: {}", key, e.getMessage(), e);
                    throw e;
                }
            } catch (Exception e) {
                log.error("Failed to register action for bean [{}]: {}", key, e.getMessage(), e);
            }
        });
    }
}
