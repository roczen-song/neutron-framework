package cn.roczen.neutron.plugin.dev.typescript.listener;

import cn.roczen.neutron.manager.IActionManager;
import cn.roczen.neutron.plugin.dev.typescript.processor.JavaMethodTranslateProcessor;
import cn.roczen.neutron.plugin.dev.typescript.properties.NeutronDevNodeAutoProperties;
import cn.roczen.neutron.plugin.dev.typescript.properties.NeutronDevTypescriptAutoProperties;
import cn.roczen.neutron.tool.FileTool;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.Assert;

import java.io.File;
import java.util.Arrays;

@Slf4j
public class NeutronDevelopTypescriptApplicationStartedListener {
    protected final ApplicationContext applicationContext;
    protected final IActionManager actionManager;
    protected final NeutronDevTypescriptAutoProperties properties;
    protected final NeutronDevNodeAutoProperties nodeAutoProperties;
    protected final ResourceLoader loader;
    private static final String[] SCRIPTS = new String[]{"neutron.ts"};

    public NeutronDevelopTypescriptApplicationStartedListener(ApplicationContext applicationContext,IActionManager actionManager,
                                                              NeutronDevTypescriptAutoProperties properties, NeutronDevNodeAutoProperties nodeAutoProperties,
                                                              ResourceLoader loader) {
        this.actionManager = actionManager;
        this.applicationContext = applicationContext;
        this.properties = properties;
        this.nodeAutoProperties = nodeAutoProperties;
        this.loader = loader;
    }

    @EventListener
    public void onApplicationEvent(ApplicationStartedEvent event) {
        copyScript();
        generateDTS();
    }

    private void generateDTS() {
        var path = getRendererScriptSavePath();
        var translator = new JavaMethodTranslateProcessor(applicationContext,actionManager);
        var script = translator.translate2TsScript();
        var dtsPath = path + "\\neutron.ts";
        FileTool.write(new File(dtsPath), script, true);
        log.info("Generated .d.ts : {}", dtsPath);
    }

    @SneakyThrows
    private void copyScript() {
        Arrays.stream(SCRIPTS).forEach(script -> {
            var resources = loader.getResource("classpath:" + properties.getPath().getSource() + "/" + script);
            var target = new File(getRendererScriptSavePath() + "/" + script);
            if (target.exists()) {
                var status = target.delete();
                if (!status) {
                    log.error("Delete File Failed : {}", target.getPath());
                }
            }
            try {
                var inputStream = resources.getInputStream();
                var scriptContent = FileTool.read(inputStream);
                FileTool.write(target, scriptContent);
                inputStream.close();
            } catch (Exception e) {
                log.error("Close InputStream Failed : {}", e.getMessage());
            }
        });
    }

    private String getRendererScriptSavePath() {
        var resources = this.getClass().getResource("/");
        if (resources == null) throw new IllegalArgumentException("Resource is null");
        var path = resources.getPath();
        if (path.endsWith("/target/classes/")) path = path.replaceAll("/target/classes/$", "");
        else if (path.endsWith("/build/classes/java/main/")) path = path.replaceAll("/build/classes/java/main/$", "");
        Assert.notNull(resources, "Not Found Scripts Dir");
        var save = new File(path).getPath();
        save += "/src/main" + this.nodeAutoProperties.getPath() + properties.getPath().getTarget();
        return new File(save).getPath();
    }

}
