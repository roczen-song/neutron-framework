package cn.roczen.neutron.view.context;

import lombok.Getter;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.TypeFactory;

public class NeutronViewFacadeContext {
    @Getter
    protected static ObjectMapper mapper = new ObjectMapper();
    @Getter
    protected static TypeFactory typeFactory = mapper.getTypeFactory();
}
