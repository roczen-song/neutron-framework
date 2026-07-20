package cn.roczen.neutron.plugin.dev.node.type;

import lombok.Getter;

@Getter
public enum PackageManagerType {
    NPM("npm", "npm install"), YARN("yarn", "yarn"), PNPM("pnpm", "pnpm install");
    private final String name;
    private final String install;

    PackageManagerType(String name, String install) {
        this.name = name;
        this.install = install;
    }
}
