package cn.roczen.neutron.plugin.gradle.extension;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;

import javax.inject.Inject;
import java.util.ArrayList;

public class NeutronTypescriptExtension {
    protected Property<Boolean> enabled;
    protected Property<Boolean> generateAuto;
    protected Property<String> generatePath;
    protected ListProperty<String> scanSkipJars;

    public Property<Boolean> getEnabled() {
        return enabled;
    }

    public Property<Boolean> getGenerateAuto() {
        return generateAuto;
    }

    public Property<String> getGeneratePath() {
        return generatePath;
    }

    public ListProperty<String> getScanSkipJars() {
        return scanSkipJars;
    }

    @Inject
    public NeutronTypescriptExtension(ObjectFactory objectFactory) {
        enabled = objectFactory.property(Boolean.class).convention(true);
        this.generateAuto = objectFactory.property(Boolean.class).convention(true);
        this.generatePath = objectFactory.property(String.class).convention("/renderer/src/neutron");
        this.scanSkipJars = objectFactory.listProperty(String.class).convention(new ArrayList<>());
    }
}
