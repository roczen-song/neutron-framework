package cn.roczen.neutron.plugin.deploy;

import org.gradle.api.Plugin;
import org.gradle.api.Project;

public class NeutronDeployPlugin implements Plugin<Project> {
    @Override
    public void apply(Project project) {
        NeutronExtension rootE = project.getExtensions().create("neutron", NeutronExtension.class);
        var extension = rootE.getDeploy();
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

        project.afterEvaluate(p -> {
            if (extension.getEnabled().get()) {
                new NeutronDeployTaskCreator(project, extension).createTasks();
            }
        });
    }
}
