package cn.roczen.neutron.plugin.gradle.generate

import cn.roczen.neutron.plugin.gradle.generate.typescript.model.ParameterType
import cn.roczen.neutron.plugin.gradle.generate.typescript.model.TsTypeModel
import cn.roczen.neutron.plugin.gradle.generate.typescript.translator.TSTranslateTool
import java.io.File
import java.lang.reflect.Modifier
import java.lang.reflect.Type
import java.net.URLClassLoader
import java.util.*
import java.util.jar.JarEntry
import java.util.jar.JarFile


class NeutronClassLoader private constructor(files: List<File>) {
    val map = mutableMapOf<String, Class<*>>()
    private val loader: ClassLoader
    val actions: List<Class<*>> by lazy { findActions() }
    val actionAliases: Map<Class<*>, List<String>> by lazy {
        findActionMap()
    }

    fun findActionMap(): Map<Class<*>, List<String>> {
        val map = mutableMapOf<Class<*>, MutableList<String>>()
        actions.forEach { action ->
            if (!map.containsKey(action))
                map[action] = mutableListOf()
            val annotation =
                action.annotations.firstOrNull { it.annotationClass.qualifiedName == "cn.roczen.neutron.annotation.Action" }
            if (annotation == null) return@forEach
            val value = annotation.annotationClass.java.getDeclaredMethod("value").invoke(annotation)
            if (value != null) {
                map[action]!!.add(value.toString())
            }
            map[action]!!.add(action.simpleName)
        }
        return map
    }

    val autowiredable: List<Class<*>> by lazy { findAutowiredable() }
    val models: List<Class<*>> by lazy { findModels() }

    companion object {
        private var instance: NeutronClassLoader? = null

        fun init(files: List<File>) {
            if (instance != null) return
            instance = NeutronClassLoader(files)
        }

        fun get(): NeutronClassLoader {
            if (instance == null) {
                throw RuntimeException("请先初始化NeutronClassLoader")
            }
            return instance!!
        }
    }

    init {
        val urls = files.filter { it.exists() }.map { it.toURI().toURL() }
        loader = URLClassLoader.newInstance(urls.toTypedArray(), ClassLoader.getSystemClassLoader())
        val classNames = loadClassNames(files, null)
        classNames.forEach {
            try {
                val clazz = loader.loadClass(it)
                map[it] = clazz
            } catch (e: ClassNotFoundException) {
                e.printStackTrace()
            }
        }
    }

    private fun findModels(): List<Class<*>> {
        val result = mutableListOf<Class<*>>()
        this.actions.forEach { action ->
            action.declaredMethods.forEach { method ->
                if (!Modifier.isPublic(method.modifiers) || Modifier.isStatic(method.modifiers)) return@forEach
                addToModel(method.returnType, result, method.genericReturnType)
                method.parameters.forEachIndexed { index, parameter ->
                    addToModel(parameter.type, result, method.genericParameterTypes[index])
                }
            }
        }
        return result
    }

    private fun addToModel(clazz: Class<*>, result: MutableList<Class<*>>, type: Type? = null) {
        val model: TsTypeModel
        try {
            model = TSTranslateTool.translateType(clazz, type)
        } catch (e: Exception) {
            throw RuntimeException("无法获取参数类型")
        }
        if (model.type == ParameterType.BASIC || model.type == ParameterType.VOID) return
        if (model.type == ParameterType.ENUM) {
            result.add(clazz)
            return
        }
        clazz.declaredFields.forEach { field ->
            if (Modifier.isStatic(field.modifiers)) return@forEach
            println("${field.name}, ${field.type}, ${field.genericType}")
            addToModel(field.type, result, field.genericType)
        }
        model.generics.forEach {
            addToModel(it, result, it.componentType)
        }
        if (model.type != ParameterType.MAP) if (!result.contains(model.clazz)) if (model.type == ParameterType.ARRAY) {
            val arrayModel = TSTranslateTool.translateType(model.clazz, type)
            if (arrayModel.type != ParameterType.BASIC) result.add(model.clazz)
        } else result.add(model.clazz)
    }


    private fun findActions(): List<Class<*>> {
        return map.values.filter { clazz ->
            clazz.annotations.any {
                it.annotationClass.qualifiedName == "cn.roczen.neutron.annotation.Action"
            }
        }
    }

    fun load(name: String): Class<*> {
        if (map.containsKey(name)) return map[name]!!
        val clazz = loader.loadClass(name)
        map[name] = clazz
        return clazz
    }

    fun loadClassNames(files: List<File>, parent: String?): List<String> {
        val result = mutableListOf<String>()
        files.forEach { file ->
            if (file.isDirectory) {
                var packageName = parent
                if (packageName != null) {
                    packageName += "${file.name}."
                } else packageName = ""
                result.addAll(loadClassNames(file.listFiles().toList(), packageName))
            } else if (file.name.endsWith(".jar")) {
                JarFile(file).use { jar ->
                    val entries: Enumeration<JarEntry> = jar.entries()
                    while (entries.hasMoreElements()) {
                        val entry = entries.nextElement()
                        val entryName = entry.getName()
                        if (!entryName.endsWith(".class") || entry.isDirectory) continue
                        if (entryName.startsWith("META-INF/")) continue
                        if (!entryName.startsWith("cn/roczen/neutron")) continue
                        result.add(entryName.replace("/", ".").substring(0, entryName.length - 6))
                    }
                }
            } else if (file.name.endsWith(".class")) {
                val className = file.name.substring(0, file.name.length - 6)
                result.add(parent + className)
            }
        }
        return result
    }

    private fun findAutowiredable(): List<Class<*>> {
        val result = mutableListOf<Class<*>>()
        map.values.filter { clazz ->
            clazz.annotations.any {
                it.annotationClass.qualifiedName == "org.springframework.boot.autoconfigure.SpringBootApplication" || it.annotationClass.qualifiedName == " org.springframework.context.annotation.Configuration"
            }
        }.forEach { clazz ->
            clazz.methods.filter { method ->
                method.annotations.any {
                    it.annotationClass.qualifiedName == "org.springframework.context.annotation.Bean"
                }
            }.forEach {
                result.add(it.returnType)
            }
        }
        map.values.filter { clazz ->
            clazz.annotations.any {
                it.annotationClass.qualifiedName == "org.springframework.stereotype.Component" || it.annotationClass.qualifiedName == "org.springframework.stereotype.Service" || it.annotationClass.qualifiedName == "org.springframework.stereotype.Repository" || it.annotationClass.qualifiedName == "org.springframework.stereotype.Configuration" || it.annotationClass.qualifiedName == "org.springframework.stereotype.RestController" || it.annotationClass.qualifiedName == "org.springframework.stereotype.Controller" || it.annotationClass.qualifiedName == "org.springframework.stereotype.Component"
            }
        }.forEach { clazz ->
            result.add(clazz)
        }
        val springBeanNames = listOf(
            "org.springframework.context.ApplicationContext",
            "org.springframework.context.ConfigurableApplicationContext",
            "org.springframework.context.ApplicationEventPublisher",
            "org.springframework.core.io.ResourceLoader",
            "org.springframework.beans.factory.BeanFactory",
            "org.springframework.beans.factory.config.ConfigurableBeanFactory",
            "org.springframework.beans.factory.ListableBeanFactory",
            "org.springframework.beans.factory.HierarchicalBeanFactory",
            "org.springframework.core.env.Environment",
            "org.springframework.core.convert.ConversionService",
            "org.springframework.context.MessageSource",
            "org.springframework.scheduling.TaskScheduler",
            "org.springframework.validation.Validator"
        )
        result.addAll(springBeanNames.map { load(it) })
        return result.filter {
            !it.isAnnotation
        }
    }
}