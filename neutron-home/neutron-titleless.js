"use strict";
var _a;
const $dragable = document.getElementsByClassName('neutron-window-dragable');
const $dragableState = {
    mouseDown: false,
    x: 0, y: 0
};
for (let $element of $dragable) {
    $element.addEventListener('mousedown', e => {
        $dragableState.mouseDown = true;
        $dragableState.x = e.clientX;
        $dragableState.y = e.clientY;
    });
    $element.addEventListener('mouseup', e => {
        $dragableState.mouseDown = false;
    });
    $element.addEventListener('mousemove', e => {
        if (!$dragableState.mouseDown)
            return;
        const x = e.clientX - $dragableState.x;
        const y = e.clientY - $dragableState.y;
        $move(x, y);
    });
}
(_a = document.querySelector('.neutron-window-dragable .neutron-window-nodrag')) === null || _a === void 0 ? void 0 : _a.addEventListener('mousedown', e => {
    e.stopPropagation();
});
//# sourceMappingURL=neutron-titleless.js.map