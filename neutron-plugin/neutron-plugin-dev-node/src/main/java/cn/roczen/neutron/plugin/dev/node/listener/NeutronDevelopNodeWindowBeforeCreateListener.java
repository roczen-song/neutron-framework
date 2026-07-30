package cn.roczen.neutron.plugin.dev.node.listener;


import cn.roczen.neutron.context.NeutronContext;
import cn.roczen.neutron.model.ModeType;
import cn.roczen.neutron.plugin.dev.node.context.NeutronDevelopNodeContext;
import cn.roczen.neutron.plugin.dev.node.executor.CommandExecutor;
import cn.roczen.neutron.plugin.dev.node.logger.NeutronDevelopNodeLogger;
import cn.roczen.neutron.plugin.dev.node.logger.NeutronTerminalLogger;
import cn.roczen.neutron.plugin.dev.node.properties.NeutronDevNodeAutoProperties;
import cn.roczen.neutron.starter.properties.NeutronAutoProperties;
import cn.roczen.neutron.tool.StringTool;
import cn.roczen.neutron.tool.Template;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.util.Assert;
import org.springframework.util.ClassUtils;

import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class NeutronDevelopNodeWindowBeforeCreateListener {
    protected final Logger log;

    {
        log = LoggerFactory.getLogger(NeutronDevelopNodeLogger.class);
    }

    protected final NeutronDevNodeAutoProperties properties;
    protected final NeutronAutoProperties neutronAutoProperties;

    private File root;
    private static final Logger terminalLogger;

    static {
        terminalLogger = LoggerFactory.getLogger(NeutronTerminalLogger.class);
    }

    public NeutronDevelopNodeWindowBeforeCreateListener(NeutronDevNodeAutoProperties properties, NeutronAutoProperties neutronAutoProperties) {
        this.neutronAutoProperties = neutronAutoProperties;
        this.properties = properties;
    }

    @EventListener
    public void onApplicationEvent(@SuppressWarnings("unused") ApplicationStartedEvent _event) {
        if (NeutronContext.getMode() != ModeType.DEV) return;
        if (StringTool.isEmpty(properties.getPath()))
            throw new IllegalArgumentException("neutron.develop.node.path cannot be null, check in application.properties/yml");
        getPath();
        verifyPackage();
        install();
        startService();
    }

    private synchronized void install() {
        var commands = properties.getPackageManager().getInstall();
        var executor = new CommandExecutor().setRoot(root).setCommands(commands).setOnReadLine(string -> {
            synchronized (NeutronDevelopNodeWindowBeforeCreateListener.this) {
                if (string != null && string.contains("Done")) {
                    NeutronDevelopNodeWindowBeforeCreateListener.this.notify();
                }
            }
        });
        executor.start();
        try {
            this.wait();
        } catch (InterruptedException e) {
            log.error("Waiting Interrupted", e);
        }
    }


    private String filterAnsiCodes(String line) {
        return line.replaceAll("\033\\[[;\\d]*m", ""); // 移除 ANSI 控制代码
    }


    private void verifyPackage() {
        var result = root.listFiles((_, name) -> "package.json".equals(name));
        if (result == null || result.length == 0)
            throw new IllegalArgumentException(String.format("Notfound package.json in %s", root.getPath()));
    }

    private void getPath() {
        File file = new File(properties.getPath());
        if (file.exists()) {
            this.root = file;
            return;
        }
        var classLoader = ClassUtils.getDefaultClassLoader();
        Assert.notNull(classLoader, "ClassLoader is null");
        var resource = classLoader.getResource("");
        if (resource == null) throw new IllegalArgumentException("Resource is null");
        var path = resource.getPath();
        if (path.startsWith(Template.DELIMITER) && path.contains(":")) {
            path = path.substring(1);
        }
        if (path.endsWith("/target/classes/")) path = path.replaceAll("/target/classes/$", "");
        else if (path.endsWith("/build/classes/java/main/")) path = path.replaceAll("/build/classes/java/main/$", "");
        var builder = new StringBuilder(path);
        builder.append(Template.DELIMITER).append("src").append(Template.DELIMITER).append("main");
        if (!properties.getPath().startsWith(Template.DELIMITER)) builder.append(Template.DELIMITER);
        builder.append(properties.getPath());
        file = new File(builder.toString());
        if (!file.exists())
            throw new IllegalArgumentException(String.format("NotFound Renderer Dictionary : %s", builder));
        this.root = file;
    }

    @SneakyThrows
    private synchronized void startService() {
        log.info("Starting Renderer Service");

        var getPortFunction = properties.getServer().getGetPortFunction();
        if (getPortFunction == null)
            throw new RuntimeException(String.format("[%s] Not Support", properties.getServer()));
        var commands = List.of(properties.getPackageManager().getName(), "run", properties.getScript());
        var port = new AtomicReference<String>();
        var status = new AtomicBoolean(false);

        var executor = new CommandExecutor().setRoot(root).setCommands(commands).setOnReadLine(string -> {
            synchronized (NeutronDevelopNodeWindowBeforeCreateListener.this) {
                if (StringTool.isEmpty(string)) return;
                var processed = filterAnsiCodes(string).trim();
                terminalLogger.debug(processed);
                if (properties.isDebug()) {
                    terminalLogger.info(processed);
                }
                StringTool.notEmptyThen(getPortFunction.apply(processed), port::set);
                if (port.get() != null) {
                    neutronAutoProperties.getWindow().getDev().setHome("http://localhost:" + port);
                    NeutronDevelopNodeContext.setPort(port.get());
                    status.set(true);
                    NeutronDevelopNodeWindowBeforeCreateListener.this.notify();
                }
            }
        });
        executor.start();
        this.wait();
        if (!status.get()) throw new RuntimeException("Renderer Service Start Failed");
        else log.info("Renderer Service Started With Port {}", port.get());
//        if (!status) throw new RuntimeException(Template.render("Renderer Service Start Failed : {}", out));

    }
}
