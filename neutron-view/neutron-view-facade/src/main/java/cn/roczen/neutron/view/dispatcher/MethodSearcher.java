package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.view.model.Request;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class MethodSearcher {
    /**
     * 候选方法排序：优先选择与请求参数运行时类型更匹配的重载；
     * 分数相同时按方法签名排序，保证重载选择的稳定可复现。
     */
    protected static final Comparator<Invocation> CANDIDATE_ORDER =
            Comparator.comparingInt(Invocation::matchScore)
                    .thenComparing(it -> it.method().toGenericString());

    protected final Object target;
    protected final String name;
    protected final Object[] args;
    protected final Map<Class<?>, Object> context;
    protected final Function<Class<?>, Optional<Object>> findAutowired;

    public MethodSearcher(Object target, Request request, Map<Class<?>, Object> context, Function<Class<?>, Optional<Object>> findAutowired) {
        this.target = target;
        this.name = request.getMethod();
        this.args = request.getArgs() == null ? new Object[0] : request.getArgs().clone();
        this.context = context;
        this.findAutowired = findAutowired;
    }

    public Optional<MethodInvoker> search() {
        List<Invocation> candidates = new ArrayList<>();
        for (Method method : getTargetClass().getDeclaredMethods()) {
            if (!method.getName().equals(name)) continue;
            resolve(method).ifPresent(candidates::add);
        }
        return candidates.stream()
                .max(CANDIDATE_ORDER)
                .map(it -> new MethodInvoker(target, it.method(), it.args()));
    }


    protected Optional<Invocation> resolve(Method method) {
        Parameter[] parameters = method.getParameters();
        Object[] values = new Object[parameters.length];
        int argIndex = 0;
        int score = 0;

        for (int i = 0; i < parameters.length; i++) {
            Class<?> paramType = parameters[i].getType();
            if (context.containsKey(paramType)) {
                values[i] = context.get(paramType);
                continue;
            }
            var autowired = findAutowired.apply(paramType);
            if (autowired.isPresent()) {
                values[i] = autowired.get();
                continue;
            }
            if (argIndex >= args.length) return Optional.empty();
            Object arg = args[argIndex++];
            values[i] = arg;
            if (paramType.isInstance(arg)) score++;
        }

        if (argIndex != args.length) return Optional.empty();
        return Optional.of(new Invocation(method, values, score));
    }

    protected Class<?> getTargetClass() {
        return target.getClass();
    }

    /**
     * 已解析完成的一次调用候选：方法、完整调用参数、与请求参数的匹配度
     */
    protected record Invocation(Method method, Object[] args, int matchScore) {
    }
}
