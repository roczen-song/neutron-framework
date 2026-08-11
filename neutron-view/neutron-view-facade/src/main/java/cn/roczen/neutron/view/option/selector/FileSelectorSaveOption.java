package cn.roczen.neutron.view.option.selector;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class FileSelectorSaveOption extends FileSelectorOption {
    protected String name;
}
