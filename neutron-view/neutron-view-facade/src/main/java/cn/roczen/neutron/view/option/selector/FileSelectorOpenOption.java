package cn.roczen.neutron.view.option.selector;

import cn.roczen.neutron.tool.NeutronStringBuilder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Accessors(chain = true)
public class FileSelectorOpenOption extends FileSelectorOption {
    protected boolean multiple = false;
    protected Set<FileSelectorFilter> filters = new HashSet<>();

    @SuppressWarnings("unused")
    public FileSelectorOpenOption filters(FileSelectorFilter... filters) {
        this.filters.addAll(Arrays.asList(filters));
        return this;
    }


    public String[] getFilterNames() {
        return filters.stream().map(FileSelectorFilter::getName).toArray(String[]::new);
    }

    public String[] getExtensions() {
        return filters.stream().map(it -> {
            var builder = new NeutronStringBuilder();
            for (var i = 0; i < it.getExtensions().size(); i++) {
                var ext = it.getExtensions().get(i);
                if (ext.contains(".")) {
                    builder.append(ext);
                } else {
                    builder.append("*.").append(ext);
                }
                if (i + 1 < it.getExtensions().size()) {
                    builder.append(";");
                }
            }
            return builder.toString();
        }).toArray(String[]::new);
    }
}
