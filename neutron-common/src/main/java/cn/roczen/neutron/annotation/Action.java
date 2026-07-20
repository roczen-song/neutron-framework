package cn.roczen.neutron.annotation;

import org.springframework.core.annotation.AliasFor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Order(Integer.MAX_VALUE - 1)
@Component
public @interface Action {
    @AliasFor(annotation = Component.class, attribute = "value")
    String value() default "";
}