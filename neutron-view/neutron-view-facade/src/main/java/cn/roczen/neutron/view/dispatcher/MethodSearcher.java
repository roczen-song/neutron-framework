package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.view.model.Request;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

public class MethodSearcher {
    protected final Object target;
    protected final String name;
    protected final Object[] args;
    protected final Map<Class<?>, Object> context;
    protected final Function<Class<?>, Optional<Object>> findAutowired;

    public MethodSearcher(Object target, Request request, Map<Class<?>, Object> context, Function<Class<?>, Optional<Object>> findAutowired) {
        this.target = target;
        this.name = request.getMethod();
        this.args = Optional.ofNullable(request.getArgs()).map(Object[]::clone).orElse(new Object[0]);
        this.context = context;
        this.findAutowired = findAutowired;
    }

    public Optional<MethodInvoker> search() {
        Class<?> targetClass = getTargetClass();
        Method[] methods = targetClass.getDeclaredMethods();

        List<Method> candidates = new ArrayList<>();
        for (Method method : methods) {
            if (isCandidateMethod(method)) {
                candidates.add(method);
            }
        }

        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        Method selected = candidates.getFirst();
        Object[] parameters = buildInvocationArguments(selected);
        return Optional.of(new MethodInvoker(target, selected, parameters));
    }

    /**
     * 判断该方法是否为候选：名称匹配，并且需要外部传入参数的数量与args长度一致
     */
    protected boolean isCandidateMethod(Method method) {
        if (!method.getName().equals(name)) {
            return false;
        }
        int needArgCount = countNeedRequestArg(method);
        return needArgCount == args.length;
    }

    /**
     * 统计该方法有多少参数需要从请求args中填充
     * 排除：context上下文提供 / findAutowired自动注入的参数
     */
    protected int countNeedRequestArg(Method method) {
        int count = 0;
        for (Parameter parameter : method.getParameters()) {
            Class<?> paramType = parameter.getType();
            if (context.containsKey(paramType)) {
                continue;
            }
            if (findAutowired.apply(paramType).isPresent()) {
                continue;
            }
            count++;
        }
        return count;
    }

    /**
     * 构建完整调用参数数组：context -> autowired -> request args
     */
    protected Object[] buildInvocationArguments(Method method) {
        Parameter[] parameters = method.getParameters();
        Object[] result = new Object[parameters.length];
        AtomicInteger argIndex = new AtomicInteger();

        for (int i = 0; i < parameters.length; i++) {
            Class<?> paramType = parameters[i].getType();
            AtomicReference<Object> reference = new AtomicReference<>();

            if (context.containsKey(paramType)) {
                reference.set(context.get(paramType));
            } else {
                findAutowired.apply(paramType).ifPresentOrElse(
                        reference::set,
                        () -> reference.set(args[argIndex.getAndIncrement()])
                );
            }
            result[i] = reference.get();
        }
        return result;
    }

    protected Class<?> getTargetClass() {
        return target.getClass();
    }
}