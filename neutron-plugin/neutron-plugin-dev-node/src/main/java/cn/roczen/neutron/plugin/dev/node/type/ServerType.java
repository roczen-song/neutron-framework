package cn.roczen.neutron.plugin.dev.node.type;

import cn.roczen.neutron.tool.RegexTool;
import lombok.Getter;

import java.util.function.Function;

public enum ServerType {
    VITE((line) -> RegexTool.match(line, ".*Local.*http.*") ? RegexTool.queryOne(line, ".*Local.*http.*(\\d{4,5}).*") : null),
    QUASAR_VITE((line) -> RegexTool.match(line, "http://localhost:[\\d]+/") ? RegexTool.queryOne(line, "http://localhost:(\\d{4,5})/") : null);

    // TODO: 2023/1/8 webpack support
    @Getter
    private final Function<String, String> getPortFunction;

    ServerType(Function<String, String> getPortFunction) {
        this.getPortFunction = getPortFunction;
    }
}
