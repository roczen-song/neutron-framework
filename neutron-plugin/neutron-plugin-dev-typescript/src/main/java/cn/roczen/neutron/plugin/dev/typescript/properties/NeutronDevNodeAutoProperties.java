package cn.roczen.neutron.plugin.dev.typescript.properties;

import cn.roczen.neutron.tool.StringTool;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "neutron.dev.node")
public class NeutronDevNodeAutoProperties {
    protected String path = "/renderer";

    public String getPath() {
        return StringTool.getStartsWith(path, "/");
    }
}
