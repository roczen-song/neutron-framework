package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.tool.CacheTool;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.StringTool;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.TypeFactory;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

@Getter
@Setter
@Slf4j
public class MethodInvoker {
    protected final Object target;
    protected final Method method;
    protected final Object[] args;
    protected final MethodHandle handle;
    protected static final ObjectMapper mapper = new ObjectMapper();

    public MethodInvoker(Object target, Method method, Object[] args) {
        this.args = this.parseArgs(method, args);
        this.method = method;
        this.target = target;
        var subject = "MethodInvoker.MethodHandle";
        var identifier = getIdentifier();
        this.handle = CacheTool.computeIfAbsent(subject, identifier, _ -> createHandle());
    }

    @SuppressWarnings("unchecked")
    protected Object[] parseArgs(Method method, Object[] args) {
        Class<?>[] paramRawTypes = method.getParameterTypes();
        Type[] paramGenericTypes = method.getGenericParameterTypes();
        int paramCount = paramRawTypes.length;

        if (args.length != paramCount) {
            throw new IllegalArgumentException("参数数量不匹配");
        }

        Object[] targetArgs = new Object[paramCount];
        TypeFactory typeFactory = mapper.getTypeFactory();

        for (int i = 0; i < paramCount; i++) {
            Object source = args[i];
            Class<?> rawCls = paramRawTypes[i];
            Type genericType = paramGenericTypes[i];
            if (source == null) {
                targetArgs[i] = null;
                continue;
            }
            if (Collection.class.isAssignableFrom(rawCls)) {
                JavaType javaType;
                if (genericType instanceof ParameterizedType) {
                    javaType = typeFactory.constructType(genericType);
                } else {
                    javaType = typeFactory.constructCollectionType(
                            (Class<? extends Collection<Object>>) rawCls, Object.class
                    );
                }
                targetArgs[i] = mapper.convertValue(source, javaType);
                continue;
            }
            if (Map.class.isAssignableFrom(rawCls)) {
                JavaType javaType;
                if (genericType instanceof ParameterizedType) {
                    javaType = typeFactory.constructType(genericType);
                } else {
                    javaType = typeFactory.constructMapType(
                            (Class<? extends Map<Object, Object>>) rawCls, Object.class, Object.class
                    );
                }
                targetArgs[i] = mapper.convertValue(source, javaType);
                continue;
            }
            if (rawCls.isInstance(source)) {
                targetArgs[i] = source;
                continue;
            }
            targetArgs[i] = mapper.convertValue(source, rawCls);
        }
        return targetArgs;
    }


    protected MethodHandle createHandle() {
        try {
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            MethodType type = MethodType.methodType(this.method.getReturnType(), method.getParameterTypes());
            MethodHandle handle = lookup.findVirtual(target.getClass(), method.getName(), type);
            handle.bindTo(target);
            return handle;
        } catch (Exception e) {
            log.error("MethodInvoker.createHandle error", e);
            return null;
        }
    }

    protected String getIdentifier() {
        return new NeutronStringBuilder().append(target.getClass().getName()).append(".").append(method.getName())
                .brackets(StringTool.join(Arrays.stream(args).map(obj -> obj.getClass().getName())))
                .toString();
    }

    public Object invoke() throws Throwable {
        if (handle != null) {
            if (args == null || args.length == 0) return handle.invoke(target);

            var newArgs = new Object[this.args.length + 1];
            newArgs[0] = target;
            System.arraycopy(this.args, 0, newArgs, 1, this.args.length);
            return handle.invokeWithArguments(newArgs);
        }
        return method.invoke(target, args);
    }
}
