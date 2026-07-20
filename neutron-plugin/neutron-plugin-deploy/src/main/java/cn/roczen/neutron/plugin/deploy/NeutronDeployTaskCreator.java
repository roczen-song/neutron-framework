package cn.roczen.neutron.plugin.deploy;

import org.apache.tools.ant.taskdefs.condition.Os;
import org.gradle.api.Project;
import org.gradle.api.tasks.Exec;
import org.gradle.api.tasks.TaskProvider;
import org.gradle.jvm.tasks.Jar;

import java.io.File;

public class NeutronDeployTaskCreator {
    private final Project project;
    private final NeutronDeployExtension extension;

    public NeutronDeployTaskCreator(Project project, NeutronDeployExtension extension) {
        this.project = project;
        this.extension = extension;
    }

    public void createTasks() {
        TaskProvider<Jar> bootJarTask = project.getTasks().named("bootJar", Jar.class);

        TaskProvider<Exec> jpackageTask = project.getTasks().register("deploy", Exec.class, task -> {
            task.dependsOn(bootJarTask);
            task.setGroup("packaging");
            task.setDescription("Package application using jpackage");

            String jpackagePath = System.getProperty("java.home") + "/bin/jpackage";
            if (Os.isFamily(Os.FAMILY_WINDOWS)) {
                jpackagePath += ".exe";
            }

            File buildDir = project.getLayout().getBuildDirectory().get().getAsFile();
            File libsDir = new File(buildDir, "libs");
            String destDir = extension.getDestDir().getOrElse(new File(buildDir, "packages").getPath());
            String appName = extension.getAppName().get();
            String mainJar = findMainJarName(libsDir);

            String finalJpackagePath = jpackagePath;
            task.doFirst(t -> {
                Exec execTask = (Exec) t;
                execTask.commandLine(
                        finalJpackagePath,
                        "--name", appName,
                        "--type", extension.getType().get(),
                        "--input", libsDir.getPath(),
                        "--main-jar", mainJar,
                        "--vendor", extension.getVendor().get(),
                        "--description", extension.getDescription().get(),
                        "--dest", destDir
                );

                for (String javaOption : extension.getJavaOptions().get()) {
                    execTask.args("--java-options", javaOption);
                }
            });
        });
    }

    private String findMainJarName(File libsDir) {
        if (libsDir.exists() && libsDir.isDirectory()) {
            File[] jars = libsDir.listFiles((dir, name) -> name.endsWith(".jar"));
            if (jars != null && jars.length > 0) {
                return jars[0].getName();
            }
        }
        return project.getName() + "-" + project.getVersion() + ".jar";
    }
}
