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
##### neutron-plugin-dev-typescript
启动时自动生成java→typescript interface、type

```groovy
compileOnly 'cn.roczen:neutron-plugin:neutron-plugin-dev-typescript:0.0.1'
```
```properties
neutron.dev.typescript.status=enabled

#自定义生成文件路径 默认为[renderer|neutron.dev.node.path]/src/neutron
neutron.dev.typescript.path.target= /src/neutron
```

###### 示例
```java
@Action("demo")
public class DemoTestAction {
    public String[] testAutowired(NeutronAction action) {
        return new String[]{action.version()};
    }

    public TestModel[] testModelArrayReturn(TestModel[] model) {
        return new TestModel[0];
    }

    public void testModelArray(TestModel[] model) {
        return;
    }

    public void testModel(TestModel model) {
        return;
    }

    public int testInt() {
        return 1;
    }

    public String testArrayInteger(List<Integer> name) {
        return "hello world2";
    }

    public String testArrayString(List<String> name) {
        return "hello world2";
    }

    public String test() {
        return "hello world";
    }

    public String test2(String name) {
        return "hello world2";
    }

    public String test3(String name, int age) {
        return "hello world3";
    }

    public String test4(Point point) {
        return "hello world4" + point;
    }
}

```
```typescript
// noinspection DuplicatedCode
declare function $bridge(data: string): Promise<string>

export interface Neutron {
   $action: <T>(action: string, method: string, ...args: object[]) => Promise<Response<T>>
}

export interface ResponseInfo {
   time: number
}

export interface Response<T> {
   uuid: string
   info: ResponseInfo
   payload: T
}


function guid() {
   function S4() {
      return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1);
   }

   return (S4() + S4() + "-" + S4() + "-" + S4() + "-" + S4() + "-" + S4() + S4() + S4());
}

// noinspection DuplicatedCode
class NeutronImpl implements Neutron {
   $action<T>(action: string, method: string, ...args: object[]): Promise<Response<T>> {
      return new Promise<Response<T>>(async (resolve, reject) => {
         try {
            const json = await $bridge(JSON.stringify({
               uuid: guid(), action, method, args
            }))
            const response = JSON.parse(json)
            resolve(response)
         } catch (e) {
            reject(e)
         }
      })
   }
}

export interface INeutronActions {
}

export const neutron: Neutron & INeutronActions = new NeutronImpl() as Neutron & INeutronActions

// Automatic Generation Start


// Automatic Generation Interface Start
export interface TestModel2 {
   keys: string[];
   id: number;
   age: number;
}

export interface TestModel {
   keys: string[];
   id: number;
   model2s: TestModel2[];
   map: Map<string, string[]>;
   age: number;
}

export interface Point {
   serialVersionUID: number;
   x: number;
   y: number;
}

// Automatic Generation Interface End

// Automatic Generation Actions Start
export interface DemoTestAction {
   test: () => Promise<Response<string>>;
   test2: (name: string) => Promise<Response<string>>;
   testModel: (model: TestModel) => Promise<Response<void>>;
   testInt: () => Promise<Response<number>>;
   test3: (name: string, age: number) => Promise<Response<string>>;
   test4: (point: Point) => Promise<Response<string>>;
   testModelArrayReturn: (model: TestModel[]) => Promise<Response<TestModel[]>>;
   testArrayInteger: (name: number[]) => Promise<Response<string>>;
   testArrayString: (name: string[]) => Promise<Response<string>>;
   testAutowired: () => Promise<Response<string[]>>;
   testModelArray: (model: TestModel[]) => Promise<Response<void>>;
}

export interface WindowAction {
   close: () => Promise<Response<void>>;
   maximize: (maximized: boolean) => Promise<Response<void>>;
   minimize: () => Promise<Response<void>>;
   isMaximized: () => Promise<Response<boolean>>;
}

export interface NeutronAction {
   version: () => Promise<Response<string>>;
}

// Automatic Generation Actions End

export interface INeutronActions {
   DemoTestAction: DemoTestAction,
   WindowAction: WindowAction,
   neutron: NeutronAction,
   window: WindowAction,
   demo: DemoTestAction,
   NeutronAction: NeutronAction
}


// Automatic Generation End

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