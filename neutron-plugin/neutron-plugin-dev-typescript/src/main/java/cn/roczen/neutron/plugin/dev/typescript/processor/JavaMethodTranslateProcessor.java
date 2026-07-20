package cn.roczen.neutron.plugin.dev.typescript.processor;

import cn.roczen.neutron.annotation.DefaultValue;
import cn.roczen.neutron.manager.IActionManager;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.ParameterType;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TSTranslateTool;
import cn.roczen.neutron.plugin.dev.typescript.processor.translate.TsTypeModel;
import cn.roczen.neutron.plugin.dev.typescript.tool.ActionMethodTool;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.tool.ReflexTool;
import cn.roczen.neutron.tool.StringTool;
import lombok.ToString;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Java方法翻译处理器，用于将Java方法翻译成TypeScript脚本
 */
public class JavaMethodTranslateProcessor {
    // Spring应用上下文
    protected final ApplicationContext context;
    protected final IActionManager actionManager;

    // 构造函数
    public JavaMethodTranslateProcessor(ApplicationContext context, IActionManager actionManager) {
        this.context = context;
        this.actionManager = actionManager;
    }

    // 用于存储转换结果的内部类
    protected static class CallResult {
        protected Map<String, String> interfaces = new HashMap<>();
        protected Map<String, String> actions = new HashMap<>();
        protected String call = "";
    }

    // 用于存储参数信息的内部类
    @ToString
    protected static class ParameterInfo {
        protected String name;
        protected TsTypeModel tsTypeModel;
        protected boolean required = false;
    }


    /**
     * 将所有动作转换为TypeScript脚本
     *
     * @return 转换后的TypeScript脚本
     */
    public String translate2TsScript() {
        // 创建一个StringBuilder对象用于拼接最终的TypeScript脚本
        var s = new NeutronStringBuilder();
        // 调用translateAllAction方法获取所有动作的翻译结果
        var result = translateAllAction();
        // 添加TypeScript的导入语句
        s.newline(2);
        s.comments("Automatic Generation Start").newline(3);
        if (!result.interfaces.isEmpty()) {
            s.comments("Automatic Generation Interface Start").newline();
            result.interfaces.values().forEach(val -> s.append(val).newline());
            s.comments("Automatic Generation Interface End").newline(2);
        }
        if (!result.actions.isEmpty()) {
            s.comments("Automatic Generation Actions Start").newline();
            result.actions.values().forEach(val -> s.append(val).newline(2));
            s.comments("Automatic Generation Actions End").newline(2);
        }

        // 添加最终的调用语句
        s.append(result.call);

        s.newline(2).comments("Automatic Generation End").newline();
        // 返回拼接好的TypeScript脚本
        return s.toString();
    }

    /**
     * 转换所有Action
     *
     * @return 转换结果
     */
    protected CallResult translateAllAction() {
        // 初始化调用结果对象
        var callResult = new CallResult();
        // 创建字符串构建器，用于拼接最终的TypeScript接口定义代码
        var builder = new NeutronStringBuilder();
        // 开始定义NeutronActions接口
        builder.space("export", "interface", "INeutronActions").space().bracketStart(NeutronStringBuilder.BracketLevel.LARGE).newline();
        // 遍历动作管理器中的所有动作
        if (!actionManager.actions().isEmpty()) {
            actionManager.actions().forEach((name, action) -> {
                // 调用translateAction方法转换每个动作
                var tempResult = translateAction(name, action);
                // 将转换后的动作信息合并到callResult中
                callResult.actions.putAll(tempResult.actions);
                callResult.interfaces.putAll(tempResult.interfaces);
                // 将转换后的TypeScript接口定义代码拼接到builder中
                builder.table().append(tempResult.call).append(",").newline();
            });
            // 移除最后一个逗号
            builder.deleteLast(2);
        }
        builder.newline().bracketEnd(NeutronStringBuilder.BracketLevel.LARGE).newline();
        // 将拼接好的TypeScript代码保存到callResult中
        callResult.call = builder.toString();
        var d = callResult.interfaces.keySet().stream().filter(it -> {
            if (!it.endsWith("[]"))
                return false;
            return callResult.interfaces.containsKey(it.replaceAll("\\[]", ""));
        }).collect(Collectors.toSet());
        d.forEach(it -> callResult.interfaces.remove(it));
        // 返回调用结果
        return callResult;
    }

    /**
     * 转换单个动作
     * 该方法用于将给定的动作实例转换为一个特定格式的描述，包括动作的类名和其方法的描述
     * 主要用于生成动作的接口定义和调用描述，以便在其他系统或模块中使用
     *
     * @param name   动作名称，用于标识动作的名称
     * @param action 动作实例，表示需要转换的具体动作对象
     * @return 返回CallResult对象，包含转换后的动作描述和接口定义
     */
    protected CallResult translateAction(String name, Object action) {
        // 获取动作实例的类
        var clazz = action.getClass();
        // 创建CallResult对象，用于存储转换结果
        var callResult = new CallResult();
        // 创建StringBuilder对象，用于构建动作的接口定义字符串
        var builder = new NeutronStringBuilder();
        // 在接口定义中添加类名
        builder.space("export", "interface", clazz.getSimpleName()).space()
                .bracketStart(NeutronStringBuilder.BracketLevel.LARGE).newline();
        // 遍历类的所有方法，过滤出可以访问的方法，并对每个方法执行转换
        Arrays.stream(clazz.getDeclaredMethods()).filter(method -> method.canAccess(action)).forEach(method -> {
            // 转换方法，获取转换结果
            var tempResult = translateMethod(method);
            // 将临时结果中的接口定义合并到转换结果中
            callResult.interfaces.putAll(tempResult.interfaces);
            // 将临时结果中的方法调用描述添加到接口定义字符串中
            builder.table().append(tempResult.call).newline();
        });
        // 结束接口定义
        builder.bracketEnd(NeutronStringBuilder.BracketLevel.LARGE);
        // 将构建好的接口定义字符串存储到转换结果中
        callResult.actions.put(clazz.getSimpleName(), builder.toString());
        // 构建并存储动作的调用描述
        callResult.call = name + ": " + clazz.getSimpleName();
        // 返回转换结果
        return callResult;
    }

    /**
     * 转换方法
     * 该方法用于将Java方法转换为TypeScript接口中的方法定义
     * 它处理方法的参数，构建TypeScript方法签名，并根据返回类型生成Promise类型
     *
     * @param method 方法
     * @return 转换结果
     */
    protected CallResult translateMethod(Method method) {
        // 创建CallResult对象，用于存储转换后的结果
        var callResult = new CallResult();
        // 获取方法的参数信息
        var parameters = getParameterInfo(method);
        // 初始化StringBuilder，用于构建TypeScript方法签名
        var script = new NeutronStringBuilder();
        script.append(method.getName()).colon().space().bracketStart(NeutronStringBuilder.BracketLevel.SMALL);
        // 遍历方法参数，构建参数部分的TypeScript代码
        if (!parameters.isEmpty()) {
            parameters.forEach(parameter -> {
                script.append(parameter.name)
                        .append(parameter.required ? ": " : "?: ")
                        .append(parameter.tsTypeModel.getTsType()).append(",").space();
            });
            // 移除最后一个逗号和空格
            var unuse = script.delete(script.length() - 2, script.length());
        }
        // 转换方法的返回类型为TypeScript类型
        var returnTsType = TSTranslateTool.translateType(method.getReturnType(), method.getGenericReturnType());

        // 完成TypeScript方法签名，包括返回类型Promise
        script.bracketEnd(NeutronStringBuilder.BracketLevel.SMALL).space()
                .space("=>", "Promise<")
                .append("Response")
                .brackets(NeutronStringBuilder.BracketLevel.EXTRA, returnTsType.getTsType())
                .append(">").semicolon();

        // 将构建好的TypeScript方法定义字符串存储到CallResult中
        callResult.call = script.toString();
        // 创建一个列表，用于存储非基础类型的参数类型
        var tsTypes = parameters.stream()
                .filter(it -> it.tsTypeModel.getType() != ParameterType.BASIC)
                .map(it -> {
                    if (it.tsTypeModel.getTsType().endsWith("[]"))
                        it.tsTypeModel.setTsType(it.tsTypeModel.getTsType().replaceAll("\\[]", ""));
                    return it.tsTypeModel;
                }).collect(Collectors.toCollection(LinkedHashSet::new));
        // 如果返回类型是对象类型，也添加到列表中
        if (returnTsType.getType() == ParameterType.OBJECT || returnTsType.getType() == ParameterType.ENUM) {
            returnTsType.setTsType(returnTsType.getTsType().replaceAll("\\[]", ""));
            tsTypes.add(returnTsType);
        }
        // 根据非基础类型的参数类型列表，获取TypeScript接口定义
        callResult.interfaces = getTsInterfaces(tsTypes);
        // 返回转换结果
        return callResult;
    }

    /**
     * 获取TypeScript接口
     *
     * @param tsTypeModels TypeScript类型集合
     * @return TypeScript接口映射
     */
    public Map<String, String> getTsInterfaces(Collection<TsTypeModel> tsTypeModels) {
        // 创建一个HashMap来存储TypeScript接口
        var map = new HashMap<String, String>();

        // 遍历TypeScript类型集合，为每个类型获取其接口并添加到映射中
        tsTypeModels.forEach(tsTypeModel -> {
            if (tsTypeModel.getType() == ParameterType.ENUM) {
                map.putAll(buildTsType(tsTypeModel));
            } else {
                map.putAll(buildTsInterface(tsTypeModel));
            }
        });

        // 返回包含所有TypeScript接口的映射
        return map;
    }

    private Map<String, String> buildTsType(TsTypeModel tsTypeModel) {
        var map = new HashMap<String, String>();
        var result = new NeutronStringBuilder();
        result.space("export", "type", tsTypeModel.getTsType(), "=").space();
        var values = Arrays.stream(tsTypeModel.getClazz().getEnumConstants())
                .map(it -> StringTool.add2BothEnds(((Enum<?>) it).name(), "\"")).toArray(String[]::new);
        result.append(StringTool.join(" | ", values));
        result.semicolon().newline();
        map.put(tsTypeModel.getTsType(), result.toString());
        return map;
    }

    /**
     * 根据Java类型生成TypeScript接口
     * <p>
     * 该方法递归地遍历给定的Java类型（TsType对象），并为该类型及其内部的复合类型生成TypeScript接口定义
     * 它将类型信息存储在一个映射中，其中键是TypeScript类型名，值是对应的TypeScript接口定义字符串
     *
     * @param tsTypeModel 包含Java类型信息的TsType对象，用于生成TypeScript接口
     * @return 一个映射，包含生成的TypeScript接口定义
     */
    public Map<String, String> buildTsInterface(TsTypeModel tsTypeModel) {
        // 初始化一个映射，用于存储TypeScript类型名和对应的接口定义
        var map = new HashMap<String, String>();

        // 初始化一个字符串构建器，用于拼接生成的TypeScript接口定义
        var result = new NeutronStringBuilder();

        // 拼接TypeScript接口定义的开头部分，包括interface关键字和类型名
        var tsTypeName = tsTypeModel.getTsType();
        if (tsTypeName.endsWith("[]")) tsTypeName = tsTypeName.substring(0, tsTypeName.length() - 2);
        result.space("export", "interface", tsTypeName)
                .space().bracketStart(NeutronStringBuilder.BracketLevel.LARGE).newline();

        // 获取给定类型的字段信息，并将其转换为TypeScript类型映射
        var fieldTsTypes = Arrays.stream(tsTypeModel.getClazz().getDeclaredFields())
                .filter(it -> !Modifier.isStatic(it.getModifiers()))
                .collect(Collectors.toMap(Field::getName, it -> TSTranslateTool.translateType(it.getType(), it.getGenericType())));

        // 遍历字段的TypeScript类型映射，拼接每个字段的TypeScript类型定义
        for (var entry : fieldTsTypes.entrySet()) {
            result.table()
                    .append(entry.getKey())
                    .colon()
                    .space()
                    .append(entry.getValue().getTsType())
                    .semicolon()
                    .newline();
        }

        // 完成TypeScript接口定义的拼接
        result.bracketEnd(NeutronStringBuilder.BracketLevel.LARGE).newline();
        // 将生成的TypeScript接口定义添加到映射中
        map.put(tsTypeModel.getTsType(), result.toString());

        // 再次遍历字段的TypeScript类型映射，为复合类型递归生成TypeScript接口定义
        for (var entry : fieldTsTypes.entrySet()) {
            // 检查字段类型是否为对象类型，并且不是Object类，同时尚未生成对应的TypeScript接口定义
            if (entry.getValue().getType() == ParameterType.OBJECT
                    && entry.getValue().getClazz() != Object.class
                    && !map.containsKey(entry.getValue().getTsType())) {
                // 递归调用，将生成的TypeScript接口定义添加到映射中
                map.putAll(buildTsInterface(entry.getValue()));
            } else if (entry.getValue().getType() == ParameterType.ENUM) {
                map.putAll(buildTsType(entry.getValue()));
            }
        }

        // 返回包含所有生成的TypeScript接口定义的映射
        return map;
    }

    /**
     * 获取方法的参数信息
     * 该方法用于解析给定方法的参数，并生成包含参数详细信息的列表
     * 主要关注参数的名称、类型、是否必填等信息，用于后续处理或文档生成
     *
     * @param method 要解析的Java方法
     * @return 包含参数信息的列表
     */
    protected List<ParameterInfo> getParameterInfo(Method method) {
        // 获取方法的所有参数
        var parameters = method.getParameters();
        // 初始化参数信息列表
        var list = new ArrayList<ParameterInfo>();

        // 遍历方法参数，收集每个参数的信息
        for (int i = 0; i < parameters.length; i++) {
            var parameter = parameters[i];
            var parameterInfo = new ParameterInfo();

            // 如果参数类型是自动注入的，则跳过，不处理此类参数
            if (ActionMethodTool.autowiredable(context, parameter.getType())) continue;

            // 获取并设置参数的名称
            parameterInfo.name = ReflexTool.getParameterName(method, i);
            // 获取参数的类型，并设置对应的TypeScript类型
            var parameterType = parameter.getType();

            parameterInfo.tsTypeModel = TSTranslateTool.translateType(parameterType, method.getGenericParameterTypes()[i]);

            // 检查参数是否有Required注解，以确定是否为必填项
            var defaultValue = parameter.getAnnotation(DefaultValue.class);
            if (defaultValue == null) parameterInfo.required = true;

            // 将收集到的参数信息添加到列表中
            list.add(parameterInfo);
        }

        // 返回参数信息列表
        return list;
    }

}
