package cn.roczen.neutron.view.option.selector;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Getter
@Accessors(chain = true)
public abstract class FileSelectorOption {
    protected String title = "";
    protected String root = null;
}
