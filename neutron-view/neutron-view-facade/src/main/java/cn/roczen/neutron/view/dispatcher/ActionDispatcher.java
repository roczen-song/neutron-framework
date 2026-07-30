package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.StringTool;
import cn.roczen.neutron.tool.Timer;
import cn.roczen.neutron.view.model.AutowiredType;
import cn.roczen.neutron.view.model.Request;
import cn.roczen.neutron.view.model.Response;
import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import javax.naming.directory.InvalidAttributesException;
import java.rmi.NoSuchObjectException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Slf4j
public class ActionDispatcher {
    protected final ActionManager actionManager;
    protected final Function<Class<?>, Object> findAutowired;

    public ActionDispatcher(ActionManager actionManager, Function<Class<?>, Object> findAutowired) {
        this.actionManager = actionManager;
        this.findAutowired = findAutowired;
    }

    public ActionDispatcher(ActionManager actionManager) {
        this.actionManager = actionManager;
        this.findAutowired = _ -> null;
    }

    @SneakyThrows
    public Response dispatch(IWebviewWindow window, Request request) {
        try {
            var timer = new Timer();
            Object action = actionManager.get(request.getAction());
            var context = getContext(window, request);
            var invoker = new MethodSearcher(action, request, context, findAutowired).search();
            if (invoker.isEmpty()) {
                var builder = new NeutronStringBuilder();
                builder.append("Method Not Found ", request.getAction(), ".", request.getMethod());
                builder.brackets(NeutronStringBuilder.BracketLevel.SMALL,
                        StringTool.join(Arrays.stream(request.getArgs()).map(it -> it.getClass().getSimpleName()))
                );
                throw new NoSuchObjectException(builder.toString());
            }
            Object result;
            try {
                result = invoker.get().invoke();
            } catch (Exception e) {
                var builder = new NeutronStringBuilder();
                builder.append("Execute Failed ").append(request.getAction()).append(".").append(request.getMethod());
                builder.brackets(NeutronStringBuilder.BracketLevel.SMALL,
                        StringTool.join(Arrays.stream(request.getArgs()).map(it -> it == null ? "null" : it.getClass().getSimpleName()))
                );
                builder.append(": ").append(e.getMessage());
                throw new InvalidAttributesException(builder.toString());
            }
            return Response.builder().uuid(request.getUuid()).payload(result).info("time", timer.stop()).build();
        } catch (Throwable e) {
            log.error("Action Dispatch Failed", e);
            throw e;
        }
    }


    protected Map<Class<?>, Object> getContext(Object... objects) {
        var context = new HashMap<Class<?>, Object>();
        for (var autowired : AutowiredType.values()) {
            Object object = findAutowired(objects, autowired.getSupport());
            if (object != null) {
                context.put(autowired.getClazz(), object);
            }
        }
        return context;
    }

    protected Object findAutowired(Object[] objects, Class<?> clazz) {
        for (var object : objects) {
            if (object == null) continue;
            if (clazz.isInstance(object))
                return object;
        }
        return null;
    }
}
