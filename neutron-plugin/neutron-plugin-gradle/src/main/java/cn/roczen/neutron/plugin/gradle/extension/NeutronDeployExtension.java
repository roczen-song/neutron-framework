package cn.roczen.neutron.plugin.gradle.extension;


import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;

import javax.inject.Inject;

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

    public Property<String> getAppName() {
        return appName;
    }

    public NeutronDeployExtension setAppName(Property<String> appName) {
        this.appName = appName;
        return this;
    }

    public Property<String> getDescription() {
        return description;
    }

    public NeutronDeployExtension setDescription(Property<String> description) {
        this.description = description;
        return this;
    }

    public Property<String> getDestDir() {
        return destDir;
    }

    public NeutronDeployExtension setDestDir(Property<String> destDir) {
        this.destDir = destDir;
        return this;
    }

    public Property<Boolean> getEnabled() {
        return enabled;
    }

    public NeutronDeployExtension setEnabled(Property<Boolean> enabled) {
        this.enabled = enabled;
        return this;
    }

    public ListProperty<String> getJavaOptions() {
        return javaOptions;
    }

    public NeutronDeployExtension setJavaOptions(ListProperty<String> javaOptions) {
        this.javaOptions = javaOptions;
        return this;
    }

    public Property<String> getType() {
        return type;
    }

    public NeutronDeployExtension setType(Property<String> type) {
        this.type = type;
        return this;
    }

    public Property<String> getVendor() {
        return vendor;
    }

    public NeutronDeployExtension setVendor(Property<String> vendor) {
        this.vendor = vendor;
        return this;
    }
}
