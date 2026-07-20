# neutron framework

#### introduction

Neutron is a framework for building desktop applications, using Java, JavaScript, HTML, and CSS.
Develop GUI using JavaScript, HTML, CSS, and render process calls to Java to support more features

#### 安装教程

1. create springboot(v>4.0) project
2. add dependencies
    1. plugin:
     ```groovy
      id 'cn.roczen.neutron.plugin.gradle' version '0.0.1'
     ```
    2. dependency:
     ```groovy
     implementation 'cn.roczen:neutron-spring-boot-starter:0.0.1'
     ```
3. create UI project,default path is 'src/main/renderer'

#### instructions for use

1. Due to JavaScript limitations, function overloading calls with the same name are currently not supported
2. enable titleless mode
   ```properties
   neutron.window.type=titleless
   ```
   Add class 'neutron window drag' to the Element that requires support for dragging windows,
   Add class 'neutron window nodrag' to elements that do not require dragging, such as operation buttons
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
//@Action register action to bean factory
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
//retuen Promise<Response>
const {payload} = await neutron.test.testMethod(arg1, arg2)
//default action name
const {payload} = await neutron.TestAction.testMethod(arg1, arg2)
```

#### plugin description

##### neutron-plugin-dev-node

automatically start dev server on startup

```groovy
compileOnly 'cn.roczen:neutron-plugin:neutron-plugin-dev-node:0.0.1'
```

```properties
neutron.dev.node.status=enabled
#customize UI project path
neutron.dev.node.path=/renderer
#customize package manager
neutron.dev.node.package-manager=yarn
#customize dev server type
neutron.dev.node.server=vite
```

##### neutron-plugin-dev-typescript

automatically generate java→typescript interface、type on startup

```groovy
compileOnly 'cn.roczen:neutron-plugin:neutron-plugin-dev-typescript:0.0.1'
```

```properties
neutron.dev.typescript.status=enabled
#customize generate file path, default path [renderer|neutron.dev.node.path]/src/neutron
neutron.dev.typescript.path.target=/src/neutron
```

###### example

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
    }

    public void testModel(TestModel model) {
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

#### participate and contribute

1. Fork this project
2. create Feat_xxx branch
3. commit code
4. create pull request

#### references

* [openjdk](https://openjdk.org/projects/jdk/25/)
* [springboot](https://spring.io/projects/spring-boot)
* [chromium](https://www.chromium.org/)