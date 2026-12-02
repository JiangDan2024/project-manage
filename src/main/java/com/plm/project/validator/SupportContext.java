package com.plm.project.validator;

import com.plm.project.common.annotation.NotNullOn;
import jakarta.validation.ConstraintValidator;
import org.hibernate.validator.internal.constraintvalidators.bv.NotNullValidator;

import java.util.HashMap;
import java.util.Map;

public class SupportContext {
    public static final Map<String, ConstraintValidator> map = new HashMap<>();

    public static ConstraintValidator getValidator(String className) {
        return map.get(className);
    }

    static {
        map.put(NotNullOn.class.getName(), new NotNullValidator());
    }

}
