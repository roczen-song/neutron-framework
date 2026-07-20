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


const R4 = () => {
    return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1);
}

const guid = () => {
    return (R4() + "-" + R4() + "-" + R4() + "-" + R4() + "-" + R4());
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
export interface FileSelectorOption {
    root: string;
    multiple: boolean;
    filters: FileSelectorFilters;
    saveName: string;
    title: string;
    type: FileSelectorOptionType;
}

export interface FileSelectorFilter {
    extensions: string[];
    name: string;
}

export type FileSelectorOptionType = "OPEN" | "SAVE";

export interface TestModel2 {
    keys: string[];
    id: number;
    age: number;
}

export interface FileSelectorFilters {
    filters: FileSelectorFilter[];
}

export interface Point {
    x: number;
    y: number;
}

export interface TestModel {
    keys: string[];
    id: number;
    model2s: TestModel2[];
    map: Map<string, string[]>;
    age: number;
}

// Automatic Generation Interface End

// Automatic Generation Actions Start
export interface DemoTestAction {
    test: () => Promise<Response<string>>;
    testArrayInteger: (name: number[]) => Promise<Response<string>>;
    testModelArrayReturn: (model: TestModel[]) => Promise<Response<TestModel[]>>;
    testAutowired: () => Promise<Response<string[]>>;
    testModelArray: (model: TestModel[]) => Promise<Response<void>>;
    testArrayString: (name: string[]) => Promise<Response<string>>;
    testInt: () => Promise<Response<number>>;
    test4: (point: Point) => Promise<Response<string>>;
    testModel: (model: TestModel) => Promise<Response<void>>;
    test3: (name: string, age: number) => Promise<Response<string>>;
    test2: (name: string) => Promise<Response<string>>;
}

export interface WindowAction {
    close: () => Promise<Response<void>>;
    isMaximized: () => Promise<Response<boolean>>;
    maximize: (maximized: boolean) => Promise<Response<void>>;
    minimize: () => Promise<Response<void>>;
}

export interface NeutronAction {
    version: () => Promise<Response<string>>;
}

export interface FileAction {
    openFileSelector: (option: FileSelectorOption) => Promise<Response<string[]>>;
}

// Automatic Generation Actions End

export interface INeutronActions {
    demo: DemoTestAction,
    DemoTestAction: DemoTestAction,
    neutron: NeutronAction,
    NeutronAction: NeutronAction,
    window: WindowAction,
    WindowAction: WindowAction,
    file: FileAction,
    FileAction: FileAction
}


// Automatic Generation End
