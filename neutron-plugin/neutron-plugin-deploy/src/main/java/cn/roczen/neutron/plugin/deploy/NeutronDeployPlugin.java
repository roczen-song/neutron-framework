package cn.roczen.neutron.plugin.deploy;

import lombok.SneakyThrows;
import org.gradle.api.GradleException;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.UnknownDomainObjectException;

@SuppressWarnings("unused")
public class NeutronDeployPlugin implements Plugin<Project> {
    @Override
    @SneakyThrows
    public void apply(Project project) {
        Object rootE;
        try {
            rootE= project.getExtensions().getByName("neutron");
        } catch (UnknownDomainObjectException e) {
            throw new GradleException("请先应用 cn.roczen.neutron.plugin.gradle 插件");
        }
        var ext = rootE.getClass().getMethod("getDeploy").invoke(rootE);
        var extension = new NeutronDeployExtension(project.getObjects());
        extension.getAppName().convention("NeutronApp-" + project.getVersion());
        extension.getType().convention("app-image");
        extension.getVendor().convention("Roczen");
        extension.getDescription().convention("Neutron Application");
        extension.getDestDir().convention(project.getLayout().getBuildDirectory().dir("packages").get().getAsFile().getPath());
        extension.getJavaOptions().addAll(
                "-Djava.net.preferIPv4Stack=true",
                "--enable-native-access=ALL-UNNAMED"
        );
        extension.getEnabled().convention(true);

        project.afterEvaluate(_ -> {
            if (extension.getEnabled().get()) {
                new NeutronDeployTaskCreator(project, extension).createTasks();
            }
        });
    }
}
