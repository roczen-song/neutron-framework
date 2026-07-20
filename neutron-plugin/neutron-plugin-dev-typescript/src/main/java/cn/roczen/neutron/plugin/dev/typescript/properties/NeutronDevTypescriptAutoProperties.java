package cn.roczen.neutron.plugin.dev.typescript.properties;

import cn.roczen.neutron.model.Status;
import cn.roczen.neutron.tool.StringTool;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "neutron.dev.typescript")
public class NeutronDevTypescriptAutoProperties {
    @Getter
    @Setter
    protected Status status = Status.ENABLED;
    private static final String prefix = "/";
    @Getter
    @Setter
    protected Paths path = new Paths();

    @Setter
    public static class Paths {
        protected String source = "/scripts";
        protected String target = "/src/neutron";

        public String getSource() {
            return StringTool.getStartsWith(source, prefix);
        }

        public String getTarget() {
            return StringTool.getStartsWith(target, prefix);
        }

    }

}
