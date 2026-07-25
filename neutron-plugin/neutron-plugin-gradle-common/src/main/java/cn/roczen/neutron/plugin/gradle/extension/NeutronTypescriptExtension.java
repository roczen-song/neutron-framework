package cn.roczen.neutron.plugin.gradle.extension;

import lombok.Getter;
import lombok.Setter;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;

import javax.inject.Inject;
import java.util.ArrayList;

@Getter
@Setter
public class NeutronTypescriptExtension {
    protected Property<Boolean> enabled;
    protected Property<Boolean> generateAuto;
    protected Property<String> generatePath;
    protected ListProperty<String> scanSkipJars;

    @Inject
    public NeutronTypescriptExtension(ObjectFactory objectFactory) {
        enabled = objectFactory.property(Boolean.class);
        this.generateAuto = objectFactory.property(Boolean.class).convention(true);
        this.generatePath = objectFactory.property(String.class).convention("/renderer/src/neutron");
        this.scanSkipJars = objectFactory.listProperty(String.class).convention(new ArrayList<>());
    }
}
