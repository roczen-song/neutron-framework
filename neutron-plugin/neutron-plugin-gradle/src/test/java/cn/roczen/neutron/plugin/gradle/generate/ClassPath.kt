package cn.roczen.neutron.plugin.gradle.generate

class ClassPath {
    companion object {

        fun getPaths(): List<String> {
            return getPath().split("\n").map { it.trim() }
        }

        fun getPath(): String {
            return """W:\\neutron-framework\\neutron-demo\\build\\classes\\java\\main
                W:\\neutron-framework\\neutron-demo\\build\\resources\\main
                W:\\neutron-framework\\neutron-spring-boot-starter\\build\\libs\\neutron-spring-boot-starter-0.0.1.jar
                W:\\neutron-framework\\neutron-view\\neutron-view-swt\\build\\libs\\neutron-view-swt-0.0.1.jar
                W:\\neutron-framework\\neutron-view\\neutron-view-facade\\build\\libs\\neutron-view-facade-0.0.1.jar
                W:\\neutron-framework\\neutron-common\\build\\libs\\neutron-common-0.0.1.jar
                C:\Repositories\gradle\caches\modules-2\files-2.1\com.github.kwhat\jnativehook\2.2.2\183dd1fb8927b008761802bb402629d5749b15d0\jnativehook-2.2.2.jar
                C:\\Repositories\\maven\\org\\springframework\\boot\\spring-boot-starter\\4.0.6\\spring-boot-starter-4.0.6.jar
                C:\\Repositories\\maven\\org\\springframework\\boot\\spring-boot-starter-logging\\4.0.6\\spring-boot-starter-logging-4.0.6.jar
                C:\\Repositories\\maven\\ch\\qos\\logback\\logback-classic\\1.5.32\\logback-classic-1.5.32.jar
                C:\\Repositories\\maven\\org\\springframework\\boot\\spring-boot-autoconfigure\\4.0.6\\spring-boot-autoconfigure-4.0.6.jar
                C:\\Repositories\\maven\\jakarta\\annotation\\jakarta.annotation-api\\3.0.0\\jakarta.annotation-api-3.0.0.jar
                C:\\Repositories\\maven\\org\\yaml\\snakeyaml\\2.5\\snakeyaml-2.5.jar
                C:\\Repositories\\maven\\ch\\qos\\logback\\logback-core\\1.5.32\\logback-core-1.5.32.jar
                C:\\Repositories\\maven\\org\\apache\\logging\\log4j\\log4j-to-slf4j\\2.25.4\\log4j-to-slf4j-2.25.4.jar
                C:\\Repositories\\maven\\org\\slf4j\\jul-to-slf4j\\2.0.17\\jul-to-slf4j-2.0.17.jar
                C:\\Repositories\\maven\\org\\slf4j\\slf4j-api\\2.0.17\\slf4j-api-2.0.17.jar
                C:\\Repositories\\maven\\tools\\jackson\\core\\jackson-databind\\3.1.2\\jackson-databind-3.1.2.jar
                C:\\Repositories\\maven\\com\\fasterxml\\jackson\\core\\jackson-annotations\\2.21\\jackson-annotations-2.21.jar
                C:\\Repositories\\maven\\tools\\jackson\\core\\jackson-core\\3.1.2\\jackson-core-3.1.2.jar
                C:\\Repositories\\maven\\org\\apache\\logging\\log4j\\log4j-api\\2.25.4\\log4j-api-2.25.4.jar
                C:\\Repositories\\maven\\org\\springframework\\boot\\spring-boot\\4.0.6\\spring-boot-4.0.6.jar
                C:\\Repositories\\maven\\org\\springframework\\spring-context\\7.0.7\\spring-context-7.0.7.jar
                C:\\Repositories\\maven\\io\\micrometer\\micrometer-observation\\1.16.5\\micrometer-observation-1.16.5.jar
                C:\\Repositories\\maven\\io\\micrometer\\micrometer-commons\\1.16.5\\micrometer-commons-1.16.5.jar
                C:\\Repositories\\maven\\org\\springframework\\spring-aop\\7.0.7\\spring-aop-7.0.7.jar
                C:\\Repositories\\maven\\org\\springframework\\spring-beans\\7.0.7\\spring-beans-7.0.7.jar
                C:\\Repositories\\maven\\org\\springframework\\spring-expression\\7.0.7\\spring-expression-7.0.7.jar
                C:\\Repositories\\maven\\org\\springframework\\spring-core\\7.0.7\\spring-core-7.0.7.jar
                C:\\Repositories\\maven\\commons-logging\\commons-logging\\1.3.6\\commons-logging-1.3.6.jar
                C:\\Repositories\\maven\\org\\jspecify\\jspecify\\1.0.0\\jspecify-1.0.0.jar
                C:\\Repositories\\gradle\\caches\\modules-2\\files-2.1\\com.alibaba.fastjson2\\fastjson2\\2.0.62\\9b96073a571470f389a8d2d9b26aded42aeb3239\\fastjson2-2.0.62.jar
                C:\\Repositories\\gradle\\caches\\modules-2\\files-2.1\\org.eclipse.platform\\org.eclipse.swt.win32.win32.x86_64\\3.131.0\\72a6c9a74da4f6c9d5243b1c47d0d708c5212001\\org.eclipse.swt.win32.win32.x86_64-3.131.0.jar
                C:\\Repositories\\gradle\\caches\\modules-2\\files-2.1\\org.eclipse.platform\\org.eclipse.swt\\3.131.0\\29dfdb4883a01db54230e934ca9147f8c2b5ac17\\org.eclipse.swt-3.131.0.jar"""
        }
    }
}