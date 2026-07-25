package cn.roczen.neutron.plugin.gradle.extension;

import org.gradle.api.Project;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.plugins.ExtensionContainer;

import javax.inject.Inject;

public class NeutronPluginExtension {
    protected final NeutronDeployExtension deploy;
    protected final NeutronTypescriptExtension typescript;
    protected final NeutronGenerateExtension generate;

    public NeutronDeployExtension getDeploy() {
        return deploy;
    }

    public NeutronTypescriptExtension getTypescript() {
        return typescript;
    }

    public NeutronGenerateExtension getGenerate() {
        return generate;
    }

    @Inject
    public NeutronPluginExtension(Project project, ObjectFactory objectFactory) {
        deploy = objectFactory.newInstance(NeutronDeployExtension.class);
        typescript = objectFactory.newInstance(NeutronTypescriptExtension.class);
        generate = objectFactory.newInstance(NeutronGenerateExtension.class);
        project.getExtensions().add("generate", generate);
        project.getExtensions().add("typescript", typescript);
        project.getExtensions().add("deploy", deploy);
    }

    public static NeutronPluginExtension obtainNeutronExtension(Project project) {
        ExtensionContainer extensions = project.getExtensions();
        NeutronPluginExtension existing = extensions.findByType(NeutronPluginExtension.class);
        if (existing != null) {
            return existing;
        }
        return extensions.create("neutron", NeutronPluginExtension.class);
    }
}
