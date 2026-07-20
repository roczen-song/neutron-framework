package cn.roczen.neutron.action;

import cn.roczen.neutron.annotation.Action;

@Action("neutron")
public class NeutronAction {
    public String version() {
        return "1.0.0";
    }
}
