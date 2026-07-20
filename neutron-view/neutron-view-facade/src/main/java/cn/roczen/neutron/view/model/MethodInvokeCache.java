package cn.roczen.neutron.view.model;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.lang.invoke.MethodHandle;

@Getter
@AllArgsConstructor
public class MethodInvokeCache {
    private MethodHandle handle;
    private String executor;
}
