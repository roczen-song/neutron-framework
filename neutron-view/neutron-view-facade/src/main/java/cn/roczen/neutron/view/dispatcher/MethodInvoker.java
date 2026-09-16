package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.tool.CacheTool;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.StringTool;
import cn.roczen.neutron.view.dispatcher.parser.*;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

@Getter
@Slf4j
public class MethodInvoker {
    protected static final String SUBJECT = "MethodInvoker.MethodHandle";
    protected static final List<IRequestArgParser> PARSERS = List.of(
            new NullRequestArgParser(),
            new ObjectRequestArgParser(),
            new CollectionRequestArgParser(),
            new MapRequestArgParser(),
            new DefaultRequestArgParser()
    );

    protected final Object target;
    protected final Method method;
    protected final Object[] args;
    protected final MethodHandle handle;

    public MethodInvoker(Object target, Method method, Object[] args) {
        this.target = target;
        this.method = method;
        this.args = this.parseArgs(method, args);
        this.handle = bind(CacheTool.computeIfAbsent(SUBJECT, getIdentifier(), _ -> createHandle()));
    }

    protected Object[] parseArgs(Method method, Object[] args) {
        var paramRawTypes = method.getParameterTypes();
        var paramGenericTypes = method.getGenericParameterTypes();
        var paramCount = paramRawTypes.length;
        var source = args == null ? new Object[0] : args;

        if (source.length != paramCount) {
            throw new IllegalArgumentException("参数数量不匹配: " + method.getName()
                    + " 需要 " + paramCount + " 个, 实际 " + source.length + " 个");
        }

        var targetArgs = new Object[paramCount];
        for (int i = 0; i < paramCount; i++) {
            targetArgs[i] = parseArg(source[i], paramRawTypes[i], paramGenericTypes[i]);
        }
        return targetArgs;
    }


    protected Object parseArg(Object source, Class<?> rawClass, Type genericType) {
        for (var parser : PARSERS) {
            try {
                return parser.parse(source, rawClass, genericType);
            } catch (ParseException _) {
            }
        }
        return source;
    }

    protected MethodHandle bind(MethodHandle handle) {
        if (handle == null || Modifier.isStatic(method.getModifiers())) return handle;
        try {
            return handle.bindTo(target);
        } catch (Exception e) {
            log.debug("MethodInvoker.bind fallback to reflection, method={}", method.getName(), e);
            return null;
        }
    }

    protected MethodHandle createHandle() {
        try {
            var lookup = MethodHandles.privateLookupIn(target.getClass(), MethodHandles.lookup());
            return lookup.unreflect(method);
        } catch (Exception e) {
            log.debug("MethodInvoker.createHandle fallback to reflection, method={}", method.getName(), e);
            return null;
        }
    }

    protected String getIdentifier() {
        return new NeutronStringBuilder()
                .append(method.getDeclaringClass().getName())
                .append(".")
                .append(method.getName())
                .brackets(StringTool.join(Arrays.stream(method.getParameterTypes()).map(Class::getName)))
                .toString();
    }

    public Object invoke() throws Throwable {
        return handle == null
                ? method.invoke(target, args)
                : handle.invokeWithArguments(args);
    }
}
