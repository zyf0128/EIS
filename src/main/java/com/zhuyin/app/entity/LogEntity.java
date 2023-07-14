package com.zhuyin.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * @author zhuyin
 */
@Data
@JsonIgnoreProperties("handler")
public class LogEntity {
    private String date;
    private String level;
    private String thread;
    private String className;
    private String methodName;
    private String lineNumber;
    private String message;
}
