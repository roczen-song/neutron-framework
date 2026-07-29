var _a;
var $dragables = document.querySelectorAll('.neutron-window-dragable');
$dragables.forEach(function ($element) {
    return $element.addEventListener('mousedown', function (e) {
        var event = e;
        neutron.window.moveStart({ x: event.clientX, y: event.clientY });
    });
});
(_a = document.querySelector('.neutron-window-dragable .neutron-window-nodrag')) === null || _a === void 0 ? void 0 : _a.addEventListener('mousedown', function (e) {
    e.stopPropagation();
});
var RESIZE_SIZE = '8px';
var $r = document.createElement('div');
var $b = document.createElement('div');
var $rb = document.createElement('div');
var $elements = [$r, $b, $rb];
$elements.forEach(function ($element) {
    $element.classList.add('neutron-window-resize');
    $element.style.position = 'absolute';
    $element.style.userSelect = 'none';
});
$r.style.cursor = 'e-resize';
$b.style.cursor = 'n-resize';
$rb.style.cursor = 'se-resize';
$r.style.width = RESIZE_SIZE;
$r.style.height = '100vh';
$r.style.top = '0';
$r.style.right = '0';
$r.addEventListener('mousedown', function (e) {
    neutron.window.resizeStart({ x: e.clientX, y: -1 });
});
$b.style.width = '100vw';
$b.style.height = RESIZE_SIZE;
$b.style.bottom = '0';
$b.style.right = '0';
$b.addEventListener('mousedown', function (e) {
    neutron.window.resizeStart({ x: -1, y: e.clientY });
});
$rb.style.width = RESIZE_SIZE;
$rb.style.height = RESIZE_SIZE;
$rb.style.right = '0';
$rb.style.bottom = '0';
$rb.addEventListener('mousedown', function (e) {
    neutron.window.resizeStart({ x: e.clientX, y: e.clientY });
});
document.body.append($r, $b, $rb);
document.body.style.overflow = 'hidden';
document.body.style.padding = '0';
document.body.style.margin = '0';
