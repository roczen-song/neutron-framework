package cn.roczen.neutron.annotation;

import java.lang.annotation.*;

/**
 * annotation for support action method arguments
 */
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DefaultValue {
    String value();
}
