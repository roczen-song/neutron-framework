package cn.roczen.neutron.view.option.selector;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class FileSelectorOption {
    @Builder.Default
    protected String title = "";
    @Builder.Default
    protected String root = null;
    @Builder.Default
    protected boolean multiple = false;
    @Builder.Default
    protected FileSelectorOptionType type = FileSelectorOptionType.OPEN;
    @Builder.Default
    protected FileSelectorFilters filters = new FileSelectorFilters();
    protected String saveName;

}
