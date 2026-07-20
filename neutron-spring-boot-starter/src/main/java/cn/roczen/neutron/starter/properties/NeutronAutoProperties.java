package cn.roczen.neutron.starter.properties;

import cn.roczen.neutron.model.Status;
import cn.roczen.neutron.model.ModeType;
import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.option.WindowOption;
import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.net.URL;


@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "neutron")
public class NeutronAutoProperties {
    protected NeutronWindowAutoProperties window = new NeutronWindowAutoProperties();

    @Getter
    @Setter
    public static class NeutronWindowAutoProperties {
        protected Status primary = Status.ENABLED;
        protected String title = "primary";
        protected DimensionAutoProperties size = DimensionAutoProperties.of(Dimension.defaultDimension());
        protected PointAutoProperties location = PointAutoProperties.of(Point.defaultPoint(Dimension.defaultDimension()));
        protected WindowOption.WindowType type = WindowOption.WindowType.NORMAL;
        protected NeutronWindowModeAutoProperties dev = new NeutronWindowModeAutoProperties("http:127.0.0.1:5173");
        protected NeutronWindowModeAutoProperties prod = new NeutronWindowModeAutoProperties("file:///dist/index.html");

        public NeutronWindowModeAutoProperties currentMode() {
            // 获取任意class的路径
            URL url = NeutronWindowModeAutoProperties.class.getProtectionDomain().getCodeSource().getLocation();
            // jar包运行时url协议是jar，ide是file
            var mode = "file".equals(url.getProtocol()) ? ModeType.DEV : ModeType.PROD;
            System.out.println("当前运行模式：" + mode);
            return mode == ModeType.DEV ? dev : prod;
        }

        @Getter
        @Setter
        @NoArgsConstructor
        @AllArgsConstructor
        public static class NeutronWindowModeAutoProperties {
            protected String home;
        }
    }


    public static class DimensionAutoProperties extends Dimension {
        public static DimensionAutoProperties of(Dimension dimension) {
            var result = new DimensionAutoProperties();
            result.setWidth(dimension.getWidth());
            result.setHeight(dimension.getHeight());
            return result;
        }
    }


    public static class PointAutoProperties extends Point {
        public static PointAutoProperties of(Point point) {
            var result = new PointAutoProperties();
            result.setX(point.getX());
            result.setY(point.getY());
            return result;
        }
    }
}
