declare function $bridge(data: string): Promise<string>

export interface Neutron {
    $action: <T>(action: string, method: string, ...args: object[]) => Promise<Response<T>>
}

export interface Request {
    uuid: string
    action: string
    method: string
    args: object[]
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
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
        const r = Math.random() * 16 | 0, v = c == 'x' ? r : (r & 0x3 | 0x8)
        return v.toString(16)
    })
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

const neutron = new NeutronImpl()