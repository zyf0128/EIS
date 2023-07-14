package com.zhuyin.app.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;


@Slf4j
public class ValidatedUtil {
    /**
     * 当实体参数未通过HibernateValidated校验时，记录日志并抛出运行时异常
     *
     * @param bindingResult 校验错误实例
     */
    public static void throwValidationException(BindingResult bindingResult) {
        for (FieldError error : bindingResult.getFieldErrors()) {
            String errorMsg = String.format("%s 参数的 %s 属性爆发错误：%s",
                    error.getObjectName(),
                    error.getField(),
                    error.getDefaultMessage());
            log.info("参数校验出现错误: {}",errorMsg);
            // 手动抛出异常，被全局异常处理捕获
            throw new RuntimeException(errorMsg);
        }
    }
}
