import org.gradle.kotlin.dsl.mavenCentral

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
//include()
//include()
//include()
//include("neutron-view:neutron-view-swt")
//include()
//include("neutron-plugin:neutron-plugin-dev-node")
//include("neutron-plugin:neutron-plugin-dev-typescript")
//include("neutron-plugin:neutron-plugin-deploy")
//include("neutron-plugin:neutron-plugin-gradle")
//include()
//include("neutron-component:neutron-component-j2ts")
//include("")