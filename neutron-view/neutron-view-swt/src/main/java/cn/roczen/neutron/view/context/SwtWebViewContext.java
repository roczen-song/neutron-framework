package cn.roczen.neutron.view.context;

import lombok.Getter;
import org.eclipse.swt.widgets.Display;

public class SwtWebViewContext {
    @Getter
    protected static Display display = new Display();
}
