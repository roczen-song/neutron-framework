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
