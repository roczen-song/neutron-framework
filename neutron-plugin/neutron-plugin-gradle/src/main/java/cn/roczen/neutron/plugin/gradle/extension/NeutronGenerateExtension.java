package cn.roczen.neutron.plugin.gradle.extension;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;

import javax.inject.Inject;
import java.util.ArrayList;

public class NeutronGenerateExtension {
    protected final Property<String> path;
    protected final ListProperty<String> scanSkipJars;
    @Inject
    public NeutronGenerateExtension(ObjectFactory objectFactory) {
        this.path = objectFactory.property(String.class).convention("/renderer/src/neutron");
        this.scanSkipJars = objectFactory.listProperty(String.class).convention(new ArrayList<>());
    }

    public Property<String> getPath() {
        return path;
    }

    public ListProperty<String> getScanSkipJars() {
        return scanSkipJars;
    }
}
