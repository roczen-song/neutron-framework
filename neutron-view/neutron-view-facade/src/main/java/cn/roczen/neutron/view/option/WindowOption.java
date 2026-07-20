package cn.roczen.neutron.view.option;

import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Point;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class WindowOption {
    @Builder.Default
    protected Dimension dimension = Dimension.defaultDimension();
    @Builder.Default
    protected Point location = Point.defaultPoint(Dimension.defaultDimension());
    @Builder.Default
    protected boolean resizable = true;
    @Builder.Default
    protected String title = "Neutron";
    @Builder.Default
    protected String home = "https://www.baidu.com/";
    @Builder.Default
    protected WindowType type = WindowType.NORMAL;

    public enum WindowType {
        NORMAL, TITLELESS, MODAL
    }
}
