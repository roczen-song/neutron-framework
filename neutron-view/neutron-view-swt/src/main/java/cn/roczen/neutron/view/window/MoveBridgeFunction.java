package cn.roczen.neutron.view.window;

import org.eclipse.swt.browser.Browser;
import org.eclipse.swt.browser.BrowserFunction;
import org.eclipse.swt.widgets.Shell;

public class MoveBridgeFunction extends BrowserFunction {
    protected Shell shell;

    public MoveBridgeFunction(Browser browser) {
        super(browser, "$move");
        shell = browser.getShell();
    }

    @Override
    public Object function(Object[] arguments) {
        var point = shell.getLocation();
        point.x += (int) ((double) arguments[0]);
        point.y += (int) ((double) arguments[1]);
        shell.setLocation(point);
        return null;
    }
}
