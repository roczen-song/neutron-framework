package cn.roczen.neutron.view.provider;

import java.awt.*;

public class AwtScreenProvider implements ScreenProvider {
    protected final Dimension screen;

    public AwtScreenProvider() {
        screen = Toolkit.getDefaultToolkit().getScreenSize();
    }

    @Override
    public double getWidth() {
        return screen.getWidth();
    }

    @Override
    public double getHeight() {
        return screen.getHeight();
    }
}