package cn.roczen.neutron.plugin.gradle.extension;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.Property;

import javax.inject.Inject;

public class NeutronTypescriptExtension {
    protected Property<Boolean> enabled;
    protected Property<Boolean> auto;

    public Property<Boolean> getAuto() {
        return auto;
    }

    public NeutronTypescriptExtension setAuto(Property<Boolean> auto) {
        this.auto = auto;
        return this;
    }

    public Property<Boolean> getEnabled() {
        return enabled;
    }

    public NeutronTypescriptExtension setEnabled(Property<Boolean> enabled) {
        this.enabled = enabled;
        return this;
    }

    @Inject
    public NeutronTypescriptExtension(ObjectFactory objectFactory) {
        enabled = objectFactory.property(Boolean.class).convention(true);
        this.auto = objectFactory.property(Boolean.class).convention(true);
    }
}
