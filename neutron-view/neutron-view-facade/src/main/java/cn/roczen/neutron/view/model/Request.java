package cn.roczen.neutron.view.model;

import cn.roczen.neutron.tool.NeutronStringBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Arrays;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Request {
    protected String uuid;
    protected Object[] args;
    protected String action;
    protected String method;


    public void setExecutor(String executor) {
        var array = executor.split("\\.");
        if (array.length != 2) throw new IllegalArgumentException("Executor Format Error : { $executor }");
        this.action = array[0];
        this.method = array[1];
    }


    public String identifier() {
        var classes = Arrays.stream(args).map(Object::getClass).toArray(Class[]::new);
        return new NeutronStringBuilder().append(action.hashCode(), method.hashCode(), args.length, Arrays.hashCode(classes)).toString();
    }

}
