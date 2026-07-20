const fs = require('fs')
const path = require('path')

// 编译输出目录，改成你实际dist目录
const DIST_DIR = './'
// 正则匹配整行 __esModule 代码
const reg = /Object\.defineProperty\(exports, "__esModule", \{ value: true \}\);?\r?\n?/g

function scanDir(dir) {
    const list = fs.readdirSync(dir)
    list.forEach(name => {
        const full = path.join(dir, name)
        const stat = fs.statSync(full)
        if (stat.isDirectory()) {
            scanDir(full)
        } else if (/\.js$/.test(name)) {
            let code = fs.readFileSync(full, 'utf8')
            if (reg.test(code)) {
                code = code.replace(reg, '')
                fs.writeFileSync(full, code, 'utf8')
                console.log('clean:', full)
            }
        }
    })
}

scanDir(DIST_DIR)