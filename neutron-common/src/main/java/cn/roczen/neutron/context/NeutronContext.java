package cn.roczen.neutron.context;

import cn.roczen.neutron.model.ModeType;
import lombok.Getter;
import lombok.Setter;

public class NeutronContext {
    @Getter
    @Setter
    protected static ModeType mode = ModeType.DEV;
}
