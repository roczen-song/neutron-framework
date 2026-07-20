package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.StringTool;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

class ActionScriptBuilder {
    protected Map<String, Object> actions;
    protected Map<Class<?>, Object> context;
    protected Function<Class<?>, Object> findAutowired;

    ActionScriptBuilder(Map<String, Object> actions, Map<Class<?>, Object> context, Function<Class<?>, Object> findAutowired) {
        this.actions = actions;
        this.context = context;
        this.findAutowired = findAutowired;
    }

    String build() {
        var scripts = new NeutronStringBuilder();
        for (var entry : actions.entrySet()) {
            var actionName = entry.getKey();
            var action = entry.getValue();
            scripts.append("neutron.").append(actionName).append(" = ");
            var methodsScript = getMethodsScript(actionName, getCustomMethods(action));
            scripts.brackets(NeutronStringBuilder.BracketLevel.LARGE, "\n" + methodsScript + "\n").newline();
            scripts.append();
        }
        return scripts.toString();
    }

    protected String getMethodsScript(String action, Method[] methods) {
        var scripts = new String[methods.length];
        for (int i = 0; i < methods.length; i++) {
            scripts[i] = getMethodScript(action, methods[i]);
        }
        return StringTool.join(",\n", scripts);
    }

    protected String getMethodScript(String action, Method method) {
        var scripts = new NeutronStringBuilder();
        var methodName = method.getName();
        scripts.append(methodName).space().colon().space();
        var parameterString = getParameterNameString(method);
        scripts.brackets(NeutronStringBuilder.BracketLevel.SMALL, parameterString);
        scripts.append(" => {").newline();
        scripts.table().append("return neutron.$action").bracketStart(NeutronStringBuilder.BracketLevel.SMALL);
        scripts.quotes(NeutronStringBuilder.QuoteLevel.SINGLE, action).append(",")
                .quotes(NeutronStringBuilder.QuoteLevel.SINGLE, methodName).append(",")
                .append(parameterString);
        scripts.bracketEnd(NeutronStringBuilder.BracketLevel.SMALL);
        scripts.newline().bracketEnd(NeutronStringBuilder.BracketLevel.LARGE);
        return scripts.toString();
    }

    protected Method[] getCustomMethods(Object object) {
        var methods = object.getClass().getDeclaredMethods();
        var customMethods = new ArrayList<Method>();
        var sameMethods = new ArrayList<String>();
        for (var method : methods) {
            var identifier = getMethodIdentifier(method);
            if (sameMethods.contains(identifier)) continue;
            sameMethods.add(identifier);
            customMethods.add(method);
        }
        return customMethods.toArray(new Method[0]);
    }


    protected String getMethodIdentifier(Method method) {
        var builder = new NeutronStringBuilder();
        builder.append(method.getName());
        var parametersString = getParameterTypeString(method);
        builder.brackets(NeutronStringBuilder.BracketLevel.SMALL, parametersString);
        return builder.toString();
    }

    protected String getParameterNameString(Method method) {
        var builder = new NeutronStringBuilder();
        var parameters = getExcludeContextParameters(method)
                .map(Parameter::getName)
                .toList();
        builder.join(parameters);
        return builder.toString();
    }

    protected String getParameterTypeString(Method method) {
        var builder = new NeutronStringBuilder();
        var parameters = getExcludeContextParameters(method)
                .map(item -> item.getType().getName())
                .toList();
        builder.join(parameters);
        return builder.toString();
    }

    protected Stream<Parameter> getExcludeContextParameters(Method method) {
        return Arrays.stream(method.getParameters())
                .filter(p -> !context.containsKey(p.getType()))
                .filter(p -> findAutowired.apply(p.getType()) == null);
    }
}
