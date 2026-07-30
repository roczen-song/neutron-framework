package cn.roczen.neutron.plugin.dev.node.listener;

import cn.roczen.neutron.context.NeutronContext;
import cn.roczen.neutron.model.ModeType;
import cn.roczen.neutron.plugin.dev.node.context.NeutronDevelopNodeContext;
import cn.roczen.neutron.plugin.dev.node.logger.NeutronDevelopNodeLogger;
import cn.roczen.neutron.tool.TaskTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

public class NeutronDevelopNodeTerminatingListener {
    protected final Logger log;

    {
        log = LoggerFactory.getLogger(NeutronDevelopNodeLogger.class);
    }

    protected boolean status = false;

    public NeutronDevelopNodeTerminatingListener() {
        Runtime.getRuntime().addShutdownHook(new Thread(this::killRenderer));
    }

    @EventListener
    public void onApplicationEvent(@SuppressWarnings("unused") ContextClosedEvent event) {
        if (NeutronContext.getMode() != ModeType.DEV) return;
        killRenderer();
    }

    private synchronized void killRenderer() {
        if (status) return;
        status = true;
        log.info("Terminating Renderer Service");
        var port = NeutronDevelopNodeContext.getPort();
        if (port == null) {
            log.error("Terminating Renderer Service Port Not Be NULL");
            return;
        }
        log.info("Terminating Renderer Service Port: {}", port);
        var pid = TaskTool.queryPidOfPort(port);
        if (pid == null) {
            log.error("Terminating Renderer Service PID Not Find With Port: {}", port);
            return;
        }
        log.info("Terminating Renderer Service PID: {}", pid);
        TaskTool.kill(pid);
        log.info("Terminated Renderer Service");
    }
}
