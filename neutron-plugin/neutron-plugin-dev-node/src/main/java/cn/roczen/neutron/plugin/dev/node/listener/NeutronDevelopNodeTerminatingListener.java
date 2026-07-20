package cn.roczen.neutron.plugin.dev.node.listener;

import cn.roczen.neutron.context.NeutronContext;
import cn.roczen.neutron.model.ModeType;
import cn.roczen.neutron.plugin.dev.node.context.NeutronDevelopNodeContext;
import cn.roczen.neutron.tool.TaskTool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

@Slf4j
public class NeutronDevelopNodeTerminatingListener {
    protected boolean status = false;

    public NeutronDevelopNodeTerminatingListener() {
        Runtime.getRuntime().addShutdownHook(new Thread(this::killRenderer));
    }

    @EventListener
    public void onApplicationEvent(ContextClosedEvent event) {
        if (NeutronContext.getMode() != ModeType.DEV) return;
        killRenderer();
    }

    private synchronized void killRenderer() {
        if (status) return;
        log.info("Terminating Renderer Service");
        if (NeutronDevelopNodeContext.getPort() == null) {
            log.error("Terminating Renderer Service Port Not Be NULL");
            status = true;
            return;
        }
        var port = NeutronDevelopNodeContext.getPort();
        log.error("Terminating Renderer Service Port: {}", port);
        var pid = TaskTool.queryPidOfPort(port);
        log.error("Terminating Renderer Service PID: {}", pid);
        var unuse = TaskTool.kill(pid);
        log.info("Terminated Renderer Service");
        status = true;
    }
}
