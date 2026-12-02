package com.plm.project.exception;

import cn.dev33.satoken.exception.NotLoginException;
import com.plm.project.common.BizCodeEnume;
import com.plm.project.common.R;
import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice("com.plm.project.controller")
public class ExpectionControllerAdvice {
    //处理校验异常统一处理
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public R<Map<String, String>> handleException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach((error) -> {
            if(StringUtils.isNotEmpty(error.getDefaultMessage())){
                errors.put(error.getObjectName(), error.getDefaultMessage());
            }
        });
        return new R(BizCodeEnume.VAILD_EXCEPTION.getCode(),BizCodeEnume.VAILD_EXCEPTION.getMessage(),errors);
    }
    //方法校验异常处理
    @ExceptionHandler(value = HandlerMethodValidationException.class)
    public R<Map<String, String>> handleException(HandlerMethodValidationException e) {
        Map<String, String> errors = new HashMap<>();
        List<ParameterValidationResult> parameterValidationResults = e.getParameterValidationResults();
        parameterValidationResults.forEach((error) -> {
            System.out.println(error.getResolvableErrors().get(0).getDefaultMessage());
            error.getResolvableErrors().forEach(ex->{
                String fieldName = "default";
                // 判断是否为字段级别的校验错误
                if (ex instanceof org.springframework.validation.FieldError) {
                    // 向下转型并获取字段名
                    fieldName = ((org.springframework.validation.FieldError) ex).getField();
                }
                errors.put(fieldName,ex.getDefaultMessage());
            });
        });
//        e.getCrossParameterValidationResults().forEach((error) -> {
//            System.out.println(error.getDefaultMessage());
//        });
        return new R(BizCodeEnume.VAILD_EXCEPTION.getCode(),BizCodeEnume.VAILD_EXCEPTION.getMessage(),errors);
    }
    //Token过期处理
    @ExceptionHandler(value = NotLoginException.class)
    public R<Map<String, String>> handleException(NotLoginException e) {
        log.error(BizCodeEnume.UNKNOW_EXCEPTION.getMessage(),e);
        return new R(BizCodeEnume.TOKEN_EXPIRE_EXCEPTION.getCode(),BizCodeEnume.TOKEN_EXPIRE_EXCEPTION.getMessage(),e.getMessage());
    }
    //其他异常统一处理
    @ExceptionHandler(value = Throwable.class)
    public R handleException(Throwable e) {
        log.error(BizCodeEnume.UNKNOW_EXCEPTION.getMessage(),e);
        return new R(BizCodeEnume.UNKNOW_EXCEPTION.getCode(),BizCodeEnume.UNKNOW_EXCEPTION.getMessage(),e.getMessage());
    }
}
