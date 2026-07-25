package cn.roczen.neutron.plugin.gradle.extension;


import lombok.Getter;
import lombok.Setter;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;

import javax.inject.Inject;

@Getter
@Setter
public class NeutronDeployExtension {
    protected Property<String> appName;

    protected Property<String> type;

    protected Property<String> vendor;

    protected Property<String> description;

    protected Property<String> destDir;

    protected ListProperty<String> javaOptions;

    protected Property<Boolean> enabled;

    @Inject
    public NeutronDeployExtension(ObjectFactory objectFactory) {
        enabled = objectFactory.property(Boolean.class);
        appName = objectFactory.property(String.class);
        type = objectFactory.property(String.class);
        vendor = objectFactory.property(String.class);
        description = objectFactory.property(String.class);
        destDir = objectFactory.property(String.class);
        javaOptions = objectFactory.listProperty(String.class);
    }
}
