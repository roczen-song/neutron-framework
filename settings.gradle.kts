pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()
        maven("https://maven.aliyun.com/repository/public")
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositories {
        mavenLocal()
        maven("https://maven.aliyun.com/repository/public")
        mavenCentral()
    }
}
rootProject.name = ("neutron-framework")
include(
    "neutron-common",
    "neutron-view",
    "neutron-view:neutron-view-facade",
    "neutron-view:neutron-view-swt",
    "neutron-plugin",
    "neutron-plugin:neutron-plugin-dev-node",
    "neutron-plugin:neutron-plugin-gradle",
    "neutron-plugin:neutron-plugin-deploy",
    "neutron-spring-boot-starter",
    "neutron-demo"
)
