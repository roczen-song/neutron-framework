const $dragable = document.getElementsByClassName('neutron-window-dragable') as HTMLCollectionOf<HTMLElement>

declare const neutron: {
    window: {
        moveStart(position: { x: number, y: number }): void
    }
}

function handleMoveStart(e: MouseEvent) {
    neutron.window.moveStart({x: e.clientX, y: e.clientY})
}

for (let $element of $dragable) {
    $element.addEventListener('mousedown', e => {
        handleMoveStart(e)
    })
}

document.querySelector('.neutron-window-dragable .neutron-window-nodrag')?.addEventListener('mousedown', e => {
    e.stopPropagation();
})