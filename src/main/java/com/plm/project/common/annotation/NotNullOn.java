package com.plm.project.common.annotation;


import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;
import com.plm.project.common.annotation.NotNullOn.List;
import jakarta.validation.Payload;

/**
 * 字段级别的注解，如果条件成立，该注解用于给字段加非空校验，如果条件不成立则不校验
 */
@Documented
@Repeatable(List.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NotNullOn {
    String on();
    String message() default "";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    //可重复注解
    @Target({ElementType.FIELD})
    @Retention(RUNTIME)
    @Documented
    @interface List {

        NotNullOn[] value();
    }
}
