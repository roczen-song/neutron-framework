var _a;
var $dragable = document.getElementsByClassName('neutron-window-dragable');
function handleMoveStart(e) {
    neutron.window.moveStart({ x: e.clientX, y: e.clientY });
}
for (var _i = 0, $dragable_1 = $dragable; _i < $dragable_1.length; _i++) {
    var $element = $dragable_1[_i];
    $element.addEventListener('mousedown', function (e) {
        handleMoveStart(e);
    });
}
(_a = document.querySelector('.neutron-window-dragable .neutron-window-nodrag')) === null || _a === void 0 ? void 0 : _a.addEventListener('mousedown', function (e) {
    e.stopPropagation();
});
