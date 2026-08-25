package cn.roczen.neutron.view.model;

import cn.roczen.neutron.tool.ServiceTool;
import cn.roczen.neutron.view.provider.ScreenProvider;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Point {
    protected double x;
    protected double y;


    public Point(double x, double y, Dimension size) {
        var screenProvider = ServiceTool.getService(ScreenProvider.class);
        if (x > 0 && x < 1) this.x = (screenProvider.getWidth() - size.getWidth()) * x;
        if (y > 0 && y < 1) this.y = (screenProvider.getHeight() - size.getHeight()) * y;
    }

    public static Point defaultPoint(Dimension dimension) {
        return new Point(0.5, 0.5, dimension);
    }

    public void set(Point p) {
        this.x = p.getX();
        this.y = p.getY();
    }
}
