package com.plm.project.common.annotation;

import com.plm.project.validator.ConditionValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 实现分条件校验时，注解都是字段级别的，无法实现根据其他的字段来决定是否校验或怎么校验，所以定义一个类级别的注解
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
@Repeatable(EnableCondition.List.class)
@Constraint(validatedBy = ConditionValidator.class)
public @interface EnableCondition {
    @Deprecated
    String message() default "";
    @Deprecated
    Class<?>[] groups() default { };
    @Deprecated
    Class<? extends Payload>[] payload() default { };


    //可重复注解
    @Target({ElementType.TYPE})
    @Retention(RUNTIME)
    @Documented
    @interface List {

        EnableCondition[] value();
    }
}
