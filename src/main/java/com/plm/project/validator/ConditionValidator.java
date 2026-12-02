package com.plm.project.validator;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ReflectUtil;
import com.plm.project.common.annotation.EnableCondition;
import com.plm.project.common.annotation.NotNullOn;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Map;

public class ConditionValidator implements ConstraintValidator<EnableCondition, Object> {

    private final ExpressionParser parser = new SpelExpressionParser();
    private final EvaluationContext elContext = new StandardEvaluationContext();

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        fillBean(value);
        Field[] fields = ReflectUtil.getFields(value.getClass());
        Boolean res = true;
        for(Field field : fields){
            Object fieldValue = ReflectUtil.getFieldValue(value, field.getName());
            Annotation[] annotations = field.getDeclaredAnnotations();
            for(Annotation annotation : annotations){
                if (annotation instanceof NotNullOn.List){
                    NotNullOn.List notNullOn = (NotNullOn.List)annotation;
                    for (NotNullOn on : notNullOn.value()) {
                        res = res && isValid(NotNullOn.class.getName(),on.message(),context,on.on(),field.getName(),fieldValue);
                    }
                }
            }
        }
        return res;
    }

    public boolean isValid(String name,String message,ConstraintValidatorContext context,String value,String fieldName,Object fieldValue){
        Boolean res = true;
        if (parseEl(value)) {
//            ConstraintValidator validator = SupportContext.getValidator(name);
//            if (!validator.isValid(fieldValue, context)) {
//                res = false;
//                context.buildConstraintViolationWithTemplate(message)
//                        .addPropertyNode(fieldName)
//                        .addConstraintViolation();
//            }
            if(fieldValue == null){
                res = false;
            }else if (fieldValue instanceof String &&((String)fieldValue).trim().isEmpty()){
                res = false;
            }

            if(!res){
                context.buildConstraintViolationWithTemplate(message)
                        .addPropertyNode(fieldName)
                        .addConstraintViolation();
            }
        }
        return res;
    }

    private void fillBean(Object object) {
        Map<String, Object> map = BeanUtil.beanToMap(object);
        map.forEach((k, v) -> elContext.setVariable(k, v));
    }

    protected Boolean parseEl(String el) {
        Expression expression = parser.parseExpression(el);
        Object value = expression.getValue(elContext);
        return Boolean.valueOf(value.toString());
    }
}
