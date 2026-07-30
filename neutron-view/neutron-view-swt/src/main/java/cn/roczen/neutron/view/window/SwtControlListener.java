package cn.roczen.neutron.view.window;

import cn.roczen.neutron.view.listener.event.NeutronWindowMovedEvent;
import cn.roczen.neutron.view.listener.event.NeutronWindowResizedEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Point;
import lombok.AllArgsConstructor;
import org.eclipse.swt.events.ControlEvent;
import org.eclipse.swt.events.ControlListener;
import org.eclipse.swt.widgets.Shell;

@AllArgsConstructor
public class SwtControlListener implements ControlListener {
    protected IWebviewWindow window;
    protected Shell shell;
    protected Point location;
    protected Dimension size;

    @Override
    public void controlMoved(ControlEvent e) {

        var l = shell.getLocation();
        location = new Point(l.x, l.y);
        NeutronListenerManager.publish(new NeutronWindowMovedEvent(window, location));
    }

    @Override
    public void controlResized(ControlEvent e) {
        var s = shell.getSize();
        size = new Dimension(s.x, s.y);
        NeutronListenerManager.publish(new NeutronWindowResizedEvent(window, size));
    }
}
