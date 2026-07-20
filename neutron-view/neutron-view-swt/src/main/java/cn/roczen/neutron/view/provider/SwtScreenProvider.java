package cn.roczen.neutron.view.provider;

import cn.roczen.neutron.view.context.SwtWebViewContext;
import org.eclipse.swt.widgets.Display;

public class SwtScreenProvider implements ScreenProvider {
    private Display display;

    public SwtScreenProvider() {
        // 懒加载Display，避免静态初始化问题
        this.display = SwtWebViewContext.getDisplay();
    }

    @Override
    public double getWidth() {
        checkDisplay();
        return display.getBounds().width;
    }

    @Override
    public double getHeight() {
        checkDisplay();
        return display.getBounds().height;
    }

    private void checkDisplay() {
        if (display.isDisposed()) {
            display = new Display();
        }
    }
}