package cn.roczen.neutron.plugin.gradle.extension;

import org.gradle.api.Project;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.plugins.ExtensionContainer;

import javax.inject.Inject;

public class NeutronPluginExtension {
    protected final NeutronDeployExtension deploy;
    protected final NeutronTypescriptExtension typescript;

    public NeutronDeployExtension getDeploy() {
        return deploy;
    }

    public NeutronTypescriptExtension getTypescript() {
        return typescript;
    }

    @Inject
    public NeutronPluginExtension(Project project, ObjectFactory objectFactory) {
        deploy = objectFactory.newInstance(NeutronDeployExtension.class);
        typescript = objectFactory.newInstance(NeutronTypescriptExtension.class);
        project.getExtensions().add("deploy", deploy);
        project.getExtensions().add("typescript", typescript);
    }

    public static NeutronPluginExtension obtainNeutronExtension(Project project) {
        ExtensionContainer extensions = project.getExtensions();
        // 先尝试按类型查找（优先推荐，类型安全）
        NeutronPluginExtension existing = extensions.findByType(NeutronPluginExtension.class);
        if (existing != null) {
            return existing;
        }
        // 不存在则新建
        return extensions.create("neutron", NeutronPluginExtension.class);
    }
}
