# neutron framework

#### 介绍

Neutron是一个使用 Java、JavaScript、HTML、CSS 构建桌面应用程序的框架。
使用JavaScript、HTML、CSS开发GUI,渲染进程内调用Java以支持更多功能

#### 安装教程

1. 创建springboot(v>4.0)项目
2. 引入依赖
    1. plugin:
    ```groovy
   id 'cn.roczen.neutron.plugin.gradle' version '0.0.1'
   ```

    2. dependency:
    ```groovy
   implementation 'cn.roczen:neutron-spring-boot-starter:0.0.1'
   ```
3. 创建UI项目,默认路径为src/main/renderer

#### 使用说明
1. 由于javascript限制,目前不支持同名函数重载调用
2. 开启无标题模式
   ```properties
   neutron.window.type=titleless
   ```
   在需要支持拖动窗口的Element上添加class 'neutron-window-dragable',
   操作按钮等不需要拖动的Element添加class 'neutron-window-nodrag'
   ```html
   <div class="neutron-window-dragable title-bar">
        <button class="neutron-window-nodrag close" onclick="handleClose()">
            <img src="./icon/close.svg" alt="">
        </button>
   </div>
   ```
##### Javascript->Java

###### Java

```java
//@Action将当前action注册到bean factory
@Action("test")
public class TestAction {
    //Spring Bean、IWebviewWindow,IWebviewWindowControl,IWebviewWindowOperation自动注入
    public Serializable testMethod(String arg1, int arg2, ApplicationContext context, 
                                   IWebviewWindow window, IWebviewWindowControl control, 
                                   IWebviewWindowOperation operation) {
        return arg1 + arg2;
    }
}
```

###### Javascript

```javascript
//返回Promise<Response>
const {payload} = await neutron.test.testMethod(arg1, arg2)
//default action name
const {payload} = await neutron.TestAction.testMethod(arg1, arg2)
```

#### 插件说明

##### neutron-plugin-dev-node

启动时自动启动dev server

```groovy
compileOnly 'cn.roczen:neutron-plugin:neutron-plugin-dev-node:0.0.1'
```
```properties
neutron.dev.node.status=enabled

#自定义UI项目路径
neutron.dev.node.path=/renderer

#自定义package manager
neutron.dev.node.package-manager=yarn

#自定义dev server type
neutron.dev.node.server=vite
```

#### 参与贡献

1. Fork 本仓库
2. 新建 Feat_xxx 分支
3. 提交代码
4. 新建 Pull Request

#### 引用

* [openjdk](https://openjdk.org/projects/jdk/25/)
* [springboot](https://spring.io/projects/spring-boot)
* [chromium](https://www.chromium.org/)