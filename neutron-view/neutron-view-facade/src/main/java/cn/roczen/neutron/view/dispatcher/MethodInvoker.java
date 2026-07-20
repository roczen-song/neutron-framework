package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.tool.CacheTool;
import cn.roczen.neutron.tool.StringTool;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.Arrays;

@Getter
@Setter
@Slf4j
public class MethodInvoker {
    protected final Object target;
    protected final Method method;
    protected final Object[] args;
    protected final MethodHandle handle;

    public MethodInvoker(Object target, Method method, Object[] args) {
        this.args = args;
        this.method = method;
        this.target = target;
        var identifier = getIdentifier();
        this.handle = CacheTool.computeIfAbsent("MethodInvoker.MethodHandle", identifier, _ -> createHandle());
    }

    protected MethodHandle createHandle() {
        try {
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            MethodType type = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
            MethodHandle handle = lookup.findVirtual(target.getClass(), method.getName(), type);
            handle.bindTo(target);
            return handle;
        } catch (Exception e) {
            log.error("MethodInvoker.createHandle error", e);
            return null;
        }
    }

    protected String getIdentifier() {
        return target.getClass().getName() + "." + method.getName() + "(" + StringTool.join(Arrays.stream(args).map(obj -> obj.getClass().getName())) + ")";
    }

    @SneakyThrows
    public Object invoke() {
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
