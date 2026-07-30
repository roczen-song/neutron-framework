package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.view.model.Request;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class MethodSearcher {
    protected final Object target;
    protected final String name;
    protected final Object[] args;
    protected final Map<Class<?>, Object> context;
    protected final Function<Class<?>, Object> findAutowired;

    public MethodSearcher(Object target, Request request, Map<Class<?>, Object> context, Function<Class<?>, Object> findAutowired) {
        this.args = request.getArgs();
        this.name = request.getMethod();
        this.target = target;
        this.context = context;
        this.findAutowired = findAutowired;
    }


    public Optional<MethodInvoker> search() {
        var targetClass = getTargetClass();
        var methods = targetClass.getDeclaredMethods();
        for (var method : methods) {
            if (!match(method)) continue;
            Object[] parameters = getParameters(method);
            var info = new MethodInvoker(target, method, parameters);
            return Optional.of(info);
        }
        return Optional.empty();
    }

    protected Object[] getParameters(Method method) {
        var parameters = method.getParameters();
        var result = new Object[parameters.length];
        var counter = 0;
        for (var i = 0; i < parameters.length; i++) {
            Object arg, arg1;
            if (context.containsKey(parameters[i].getType())) {
                arg = context.get(parameters[i].getType());
            } else if ((arg1 = findAutowired.apply(parameters[i].getType())) != null) {
                arg = arg1;
            } else {
                arg = this.args[counter++];
            }
            result[i] = arg;
        }
        return result;
    }

    protected boolean match(Method method) {
        if (!method.getName().equals(name)) return false;
        var counter = 0;
        for (var parameter : method.getParameters()) {
            if (context.containsKey(parameter.getType())) continue;
            if (findAutowired.apply(parameter.getType()) != null) continue;
            counter++;
        }
        return counter == args.length;
    }

    protected Class<?> getTargetClass() {
        return target.getClass();
    }
}
