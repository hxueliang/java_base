package com.hxl.aspect;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 1.定义注解 @Log
 */
@Retention(RetentionPolicy.RUNTIME) // 注释必须在运行期有效
@Target(ElementType.METHOD) // 注释只能用在方法上
public @interface Log {
    public abstract String value();

    public abstract int age() default 18;
}
