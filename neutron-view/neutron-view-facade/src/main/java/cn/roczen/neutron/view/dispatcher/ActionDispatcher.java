package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.StringTool;
import cn.roczen.neutron.tool.Stopwatch;
import cn.roczen.neutron.view.event.NeutronExecuteFailEvent;
import cn.roczen.neutron.view.event.NeutronExecutedEvent;
import cn.roczen.neutron.view.event.NeutronExecuteEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import cn.roczen.neutron.view.model.AutowiredType;
import cn.roczen.neutron.view.model.Request;
import cn.roczen.neutron.view.model.Response;
import cn.roczen.neutron.view.window.IWebviewWindow;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.rmi.NoSuchObjectException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

@Slf4j
public class ActionDispatcher {
    protected final ActionManager actionManager;
    protected final Function<Class<?>, Optional<Object>> findAutowiredFunction;

    public ActionDispatcher(ActionManager actionManager, Function<Class<?>, Optional<Object>> findAutowiredFunction) {
        this.actionManager = actionManager;
        this.findAutowiredFunction = findAutowiredFunction;
    }

    public ActionDispatcher(ActionManager actionManager) {
        this.actionManager = actionManager;
        this.findAutowiredFunction = _ -> Optional.empty();
    }

    @SneakyThrows
    public Response dispatch(IWebviewWindow window, Request request) {
        var stopwatch = new Stopwatch();
        try {
            NeutronListenerManager.publish(new NeutronExecuteEvent(request));
            Object action = actionManager.get(request.getAction());
            var invoker = findMethodInvoker(window, request, action);
            Object result = null;
            try {
                result = invoker.invoke();
                NeutronListenerManager.publish(new NeutronExecutedEvent(action, invoker.method, invoker.args, result));
            } catch (Throwable e) {
                var count = NeutronListenerManager.publish(new NeutronExecuteFailEvent(request, action, invoker.method, invoker.args, e));
                if (count == 0) {
                    var message = buildFailMessage(request, e);
                    throw new RuntimeException(message, e);
                }
            }
            return Response.builder().uuid(request.getUuid()).payload(result).info("time", stopwatch.stop()).build();
        } catch (Throwable e) {
            log.error("Action Dispatch Failed", e);
            throw e;
        }
    }

    protected String buildFailMessage(Request request, Throwable e) {
        var builder = new NeutronStringBuilder();
        builder.append("Execute Failed ").append(request.getAction()).append(".").append(request.getMethod());
        builder.brackets(NeutronStringBuilder.BracketLevel.SMALL,
                StringTool.join(Arrays.stream(request.getArgs()).map(it -> it == null ? "null" : it.getClass().getSimpleName()))
        );
        builder.append(": ").append(e.getMessage());
        return builder.toString();
    }

    protected MethodInvoker findMethodInvoker(IWebviewWindow window, Request request, Object action) throws NoSuchObjectException {
        var context = getContext(window, request);
        return new MethodSearcher(action, request, context, findAutowiredFunction).search().orElseThrow(() -> {
            var builder = new NeutronStringBuilder();
            builder.append("Method Not Found ", request.getAction(), ".", request.getMethod());
            builder.brackets(NeutronStringBuilder.BracketLevel.SMALL,
                    StringTool.join(Arrays.stream(request.getArgs()).map(it -> it.getClass().getSimpleName()))
            );
            return new NoSuchObjectException(builder.toString());
        });
    }

    protected Map<Class<?>, Object> getContext(Object... objects) {
        var context = new HashMap<Class<?>, Object>();
        for (var autowired : AutowiredType.values()) {
            Object object = findAutowired(objects, autowired.getSupport());
            if (object == null) continue;
            context.put(autowired.getClazz(), object);
        }
        return context;
    }

    protected Object findAutowired(Object[] objects, Class<?> clazz) {
        for (var object : objects) {
            if (!clazz.isInstance(object)) continue;
            return object;
        }
        return null;
    }
}
