/*--------auto generate <basic> start--------*/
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
    return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1)
}

const guid = () => {
    return (R4() + "-" + R4() + "-" + R4() + "-" + R4() + "-" + R4())
}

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
/*--------auto generate <basic> end--------*/


/*--------auto generate <actions> start--------*/
export interface DemoTestAction {
    //generate from class : cn.roczen.neutron.demo.DemoTestAction

    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testModel(model : cn.roczen.neutron.demo.TestModel)
    testModel: (model: TestModel) => Promise<Response<void>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testEnum()
    testEnum: () => Promise<Response<Status>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testLong()
    testLong: () => Promise<Response<number>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testMulti(name : java.lang.String, age : int)
    testMulti: (name: string, age: number) => Promise<Response<string>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testInt()
    testInt: () => Promise<Response<number>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testArrayString(name : java.util.List)
    testArrayString: (name: string[]) => Promise<Response<string>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testInnerEnum()
    testInnerEnum: () => Promise<Response<WindowType>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testComplex(point : cn.roczen.neutron.view.model.Point, points : cn.roczen.neutron.view.model.Point[], pointList : java.util.List, map : java.util.Map)
    testComplex: (point: Point, points: Point[], pointList: Point[], map: Map<string, Point>) => Promise<Response<string>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testModelArrayReturn(model : cn.roczen.neutron.demo.TestModel[])
    testModelArrayReturn: (model: TestModel[]) => Promise<Response<TestModel[]>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testListInteger(name : java.util.List)
    testListInteger: (name: number[]) => Promise<Response<string>>
    //generate from method : cn.roczen.neutron.demo.DemoTestAction.testModelArray(model : cn.roczen.neutron.demo.TestModel[])
    testModelArray: (model: TestModel[]) => Promise<Response<void>>
}

export interface FileAction {
    //generate from class : cn.roczen.neutron.view.action.FileAction

    //generate from method : cn.roczen.neutron.view.action.FileAction.openFileSelector(operation : cn.roczen.neutron.view.window.IWebviewWindowOperation, option : cn.roczen.neutron.view.option.selector.FileSelectorOption)
    openFileSelector: (operation: IWebviewWindowOperation, option: FileSelectorOption) => Promise<Response<string[]>>
}

export interface WindowAction {
    //generate from class : cn.roczen.neutron.view.action.WindowAction

    //generate from method : cn.roczen.neutron.view.action.WindowAction.close(control : cn.roczen.neutron.view.window.IWebviewWindowControl)
    close: (control: IWebviewWindowControl) => Promise<Response<void>>
    //generate from method : cn.roczen.neutron.view.action.WindowAction.minimize(control : cn.roczen.neutron.view.window.IWebviewWindowControl)
    minimize: (control: IWebviewWindowControl) => Promise<Response<void>>
    //generate from method : cn.roczen.neutron.view.action.WindowAction.maximize(control : cn.roczen.neutron.view.window.IWebviewWindowControl, maximized : boolean)
    maximize: (control: IWebviewWindowControl, maximized: boolean) => Promise<Response<void>>
    //generate from method : cn.roczen.neutron.view.action.WindowAction.isMaximized(control : cn.roczen.neutron.view.window.IWebviewWindowControl)
    isMaximized: (control: IWebviewWindowControl) => Promise<Response<boolean>>
}

export interface NeutronAction {
    //generate from class : cn.roczen.neutron.action.NeutronAction

    //generate from method : cn.roczen.neutron.action.NeutronAction.version()
    version: () => Promise<Response<string>>
}

/*--------auto generate <actions> end--------*/


/*--------auto generate <models> start--------*/

//generate from class : cn.roczen.neutron.demo.TestModel2
export interface TestModel2 {
    id: number
    age: number
    keys: string[]
    requestorTypes: RequestorType[]
}

//generate from class : cn.roczen.neutron.demo.TestModel
export interface TestModel {
    id: number
    age: number
    keys: string[]
    model2s: TestModel2[]
    map: Record<string, string>
}

//generate from class : cn.roczen.neutron.model.Status
export type Status = "ENABLED" | "DISABLED" | "$VALUES"

//generate from class : cn.roczen.neutron.view.option.WindowOption.WindowType
export type WindowType = "NORMAL" | "TITLELESS" | "MODAL" | "$VALUES"

//generate from class : cn.roczen.neutron.view.model.Point
export interface Point {
    x: number
    y: number
}

//generate from class : cn.roczen.neutron.view.window.IWebviewWindowOperation
export interface IWebviewWindowOperation {
}

//generate from class : cn.roczen.neutron.view.option.selector.FileSelectorOptionType
export type FileSelectorOptionType = "OPEN" | "SAVE" | "$VALUES"

//generate from class : cn.roczen.neutron.view.option.selector.FileSelectorFilter
export interface FileSelectorFilter {
    name: string
    extensions: string[]
    IMAGE: FileSelectorFilter
    TEXT: FileSelectorFilter
    VIDEO: FileSelectorFilter
    AUDIO: FileSelectorFilter
    ALL: FileSelectorFilter
}

//generate from class : cn.roczen.neutron.view.option.selector.FileSelectorFilters
export interface FileSelectorFilters {
    filters: FileSelectorFilter[]
}

//generate from class : cn.roczen.neutron.view.option.selector.FileSelectorOption
export interface FileSelectorOption {
    title: string
    root: string
    multiple: boolean
    type: FileSelectorOptionType
    filters: FileSelectorFilters
    saveName: string
}

//generate from class : cn.roczen.neutron.view.window.IWebviewWindowControl
export interface IWebviewWindowControl {
}

/*--------auto generate <models> end--------*/
