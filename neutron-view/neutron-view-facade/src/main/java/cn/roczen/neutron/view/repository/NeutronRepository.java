package cn.roczen.neutron.view.repository;

import cn.roczen.neutron.tool.FileTool;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j
public class NeutronRepository {

    public static final String REPOSITORY_PATH = System.getProperty("user.home") + "/.neutron/neutron.repository.json";

    protected final Map<String, Object> map = new ConcurrentHashMap<>();
    protected final ObjectMapper mapper = new ObjectMapper();
    private final ReentrantLock ioLock = new ReentrantLock();

    private NeutronRepository() {
    }

    private static final NeutronRepository instance = new NeutronRepository();

    public static NeutronRepository instance() {
        return instance;
    }

    public void set(String key, Object value) {
        if (key == null) {
            log.warn("Repository set ignore null key");
            return;
        }
        map.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> Optional<T> get(String key, Class<T> clazz) {
        if (key == null || clazz == null)
            return Optional.empty();

        Object raw = map.get(key);
        if (raw == null)
            return Optional.empty();

        if (clazz.isInstance(raw))
            return Optional.of((T) raw);

        try {
            T val = mapper.convertValue(raw, clazz);
            return Optional.of(val);
        } catch (Exception e) {
            log.error("Repository get convert error, key={}, target={}", key, clazz.getName(), e);
            return Optional.empty();
        }
    }

    @SuppressWarnings("unused")
    public void remove(String key) {
        if (key != null) {
            map.remove(key);
        }
    }

    @SuppressWarnings("unused")
    public boolean containsKey(String key) {
        return key != null && map.containsKey(key);
    }

    public void save() {
        if (!ioLock.tryLock()) {
            log.warn("Repository save skip: io operation is running");
            return;
        }
        try {
            File targetFile = new File(REPOSITORY_PATH);
            File parent = targetFile.getParentFile();
            if (!parent.exists() && !parent.mkdirs()) {
                log.error("NeutronRepository save: cannot create dir {}", parent.getAbsolutePath());
                return;
            }
            String json = mapper.writeValueAsString(map);
            FileTool.saveWrite(targetFile, json, false);
            log.info("NeutronRepository saved to {}", targetFile.getAbsolutePath());
        } catch (Exception e) {
            log.error("NeutronRepository save error", e);
        } finally {
            ioLock.unlock();
        }
    }

    @SuppressWarnings("unchecked")
    public void load() {
        ioLock.lock();
        try {
            File file = new File(REPOSITORY_PATH);
            if (!file.exists()) {
                log.debug("Repository file not exist, skip load:{}", REPOSITORY_PATH);
                return;
            }
            if (!file.canRead()) {
                log.error("Repository file cannot read:{}", REPOSITORY_PATH);
                return;
            }
            String content = FileTool.read(file);
            Map<String, Object> loaded = mapper.readValue(content, Map.class);
            map.clear();
            map.putAll(loaded);
            log.info("NeutronRepository loaded from {}", REPOSITORY_PATH);
        } catch (Exception e) {
            log.error("NeutronRepository load error", e);
        } finally {
            ioLock.unlock();
        }
    }
}