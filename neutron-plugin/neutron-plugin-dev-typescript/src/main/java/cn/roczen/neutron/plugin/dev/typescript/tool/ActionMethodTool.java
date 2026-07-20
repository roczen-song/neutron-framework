package cn.roczen.neutron.plugin.dev.typescript.tool;

import cn.roczen.neutron.view.model.AutowiredType;
import cn.roczen.neutron.view.window.IWebviewWindow;
import cn.roczen.neutron.view.window.IWebviewWindowControl;
import org.springframework.context.ApplicationContext;


import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class ActionMethodTool {
    public static Set<Class<?>> autowiredable = Arrays.stream(AutowiredType.values()).map(AutowiredType::getClazz)
            .collect(Collectors.toSet());

    public static boolean autowiredable(ApplicationContext context, Class<?> clazz) {
        if (clazz.isPrimitive()) return false;
        if (autowiredable.contains(clazz)) return true;
        if (context != null) {
            return !context.getBeansOfType(clazz).isEmpty();
        }
        return false;
    }


}
