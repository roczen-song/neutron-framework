const $dragables = document.querySelectorAll('.neutron-window-dragable')

declare const neutron: {
    window: {
        moveStart(position: { x: number, y: number }): void
        resizeStart(position: { x: number, y: number }): void
    }
}

$dragables.forEach($element =>
    $element.addEventListener('mousedown', e => {
        const event = e as MouseEvent
        neutron.window.moveStart({x: event.clientX, y: event.clientY})
    })
)

document.querySelector('.neutron-window-dragable .neutron-window-nodrag')?.addEventListener('mousedown', e => {
    e.stopPropagation();
})

const RESIZE_SIZE = '8px'
const $r = document.createElement('div')
const $b = document.createElement('div')
const $rb = document.createElement('div')
const $elements = [$r, $b, $rb]
$elements.forEach($element => {
    $element.classList.add('neutron-window-resize')
    $element.style.position = 'absolute'
    $element.style.userSelect = 'none'

})
$r.style.cursor = 'e-resize'
$b.style.cursor = 'n-resize'
$rb.style.cursor = 'se-resize'

$r.style.width = RESIZE_SIZE
$r.style.height = '100vh'
$r.style.top = '0'
$r.style.right = '0'
$r.addEventListener('mousedown', e => {
    neutron.window.resizeStart({x: e.clientX, y: -1})
})

$b.style.width = '100vw'
$b.style.height = RESIZE_SIZE
$b.style.bottom = '0'
$b.style.right = '0'
$b.addEventListener('mousedown', e => {
    neutron.window.resizeStart({x: -1, y: e.clientY})
})

$rb.style.width = RESIZE_SIZE
$rb.style.height = RESIZE_SIZE
$rb.style.right = '0'
$rb.style.bottom = '0'
$rb.addEventListener('mousedown', e => {
    neutron.window.resizeStart({x: e.clientX, y: e.clientY})
})

document.body.append($r, $b, $rb)
document.body.style.overflow = 'hidden'
document.body.style.padding = '0'
document.body.style.margin = '0'