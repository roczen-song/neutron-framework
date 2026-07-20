package cn.roczen.neutron.plugin.deploy;

import lombok.Getter;
import org.gradle.api.Project;
import org.gradle.api.model.ObjectFactory;

import javax.inject.Inject;

@Getter
public class NeutronExtension {
    protected final NeutronDeployExtension deploy;

    @Inject
    public NeutronExtension(Project project, ObjectFactory objectFactory) {
        deploy = objectFactory.newInstance(NeutronDeployExtension.class);
        project.getExtensions().add("deploy", deploy);
    }
}
