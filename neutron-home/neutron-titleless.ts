const $dragable = document.getElementsByClassName('neutron-window-dragable') as HTMLCollectionOf<HTMLElement>

const $dragableState = {
    mouseDown: false,
    x: 0, y: 0
}

declare function $move(x: number, y: number): void

for (let $element of $dragable) {
    $element.addEventListener('mousedown', e => {
        $dragableState.mouseDown = true
        $dragableState.x = e.clientX
        $dragableState.y = e.clientY
    })
    $element.addEventListener('mouseup', e => {
        $dragableState.mouseDown = false
    })
    $element.addEventListener('mousemove', e => {
        if (!$dragableState.mouseDown) return
        const x = e.clientX - $dragableState.x
        const y = e.clientY - $dragableState.y
        $move(x, y)
    })
}

document.querySelector('.neutron-window-dragable .neutron-window-nodrag')?.addEventListener('mousedown', e => {
    e.stopPropagation();
})