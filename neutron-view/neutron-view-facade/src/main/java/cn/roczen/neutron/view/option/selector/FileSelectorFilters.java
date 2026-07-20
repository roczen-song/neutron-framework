package cn.roczen.neutron.view.option.selector;

import cn.roczen.neutron.tool.NeutronStringBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FileSelectorFilters {
    protected Set<FileSelectorFilter> filters = new HashSet<>();

    public FileSelectorFilters filters(FileSelectorFilter... filters) {
        this.filters.addAll(Arrays.stream(filters).toList());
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
            it.getExtensions().forEach(ext -> {

            });
            return builder.toString();
        }).toArray(String[]::new);
    }
}
