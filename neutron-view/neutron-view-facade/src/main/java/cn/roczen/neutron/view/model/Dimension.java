package cn.roczen.neutron.view.model;

import cn.roczen.neutron.tool.ServiceTool;
import cn.roczen.neutron.view.provider.ScreenProvider;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Dimension {
    protected double width;
    protected double height;

    public Dimension(java.awt.Dimension d) {
        this.height = d.height;
        this.width = d.width;
    }

    public static Dimension defaultDimension() {
        var screenProvider = ServiceTool.getService(ScreenProvider.class);
        return new Dimension(screenProvider.getWidth() * 0.6, screenProvider.getHeight() * 0.6);
    }

    public double getWidth() {
        var screenProvider = ServiceTool.getService(ScreenProvider.class);
        return width > 1 ? width : width * screenProvider.getWidth();
    }

    public double getHeight() {
        var screenProvider = ServiceTool.getService(ScreenProvider.class);
        return height > 1 ? height : height * screenProvider.getHeight();
    }

    public void set(Dimension s) {
        this.width = s.getWidth();
        this.height = s.getHeight();
    }
}
