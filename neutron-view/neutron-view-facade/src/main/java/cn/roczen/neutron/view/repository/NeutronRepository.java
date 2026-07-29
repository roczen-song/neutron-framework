package cn.roczen.neutron.view.repository;

import cn.roczen.neutron.tool.FileTool;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class NeutronRepository {
    protected Map<String, Object> map = new ConcurrentHashMap<>();
    protected static final String REPOSITORY_PATH = System.getProperty("user.home") + "/.neutron/neutron.repository.json";
    protected ObjectMapper mapper = new ObjectMapper();

    private NeutronRepository() {
    }

    private static final NeutronRepository instance = new NeutronRepository();

    public static NeutronRepository instance() {
        return instance;
    }

    public void set(String key, Object value) {
        map.put(key, value);
    }

    public <T> Optional<T> get(String key, Class<T> clazz) {
        return Optional.ofNullable(mapper.readValue(mapper.writeValueAsString(map.get(key)), clazz));
    }

    public void save() {
        File file = new File(REPOSITORY_PATH);
        if (!file.exists() && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            FileTool.write(file, mapper.writeValueAsString(map), false);
        } catch (Exception e) {
            log.error("save error", e);
        }
        log.info("save");
    }

    public void load() {
        File file = new File(REPOSITORY_PATH);
        if (!file.exists()) {
            return;
        }
        String content = FileTool.read(file);
        try {
            map = new ConcurrentHashMap<String, Object>(mapper.readValue(content, Map.class));
        } catch (Exception e) {
            log.error("load error", e);
        }
        log.info("load");
    }
}
