package cn.roczen.neutron.plugin.dev.node.properties;


import cn.roczen.neutron.model.Status;
import cn.roczen.neutron.plugin.dev.node.type.PackageManagerType;
import cn.roczen.neutron.plugin.dev.node.type.ServerType;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@Accessors(chain = true)
@ConfigurationProperties(prefix = "neutron.dev.node")
public class NeutronDevNodeAutoProperties {
    protected Status status = Status.ENABLED;
    protected boolean debug = false;
    protected String path = "/renderer";
    protected String dist = "/dist";
    protected PackageManagerType packageManager = PackageManagerType.YARN;
    protected String script = "dev";
    protected ServerType server = ServerType.VITE;
}
