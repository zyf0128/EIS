package com.zhuyin.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author zhuyin
 * 暂时 不使用这个类
 */

//@Configuration
public class FileMapConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        System.out.println("配置文件已经生效");
        registry.addResourceHandler("/public/**").addResourceLocations("file: C:\\code\\EmpInfoSys\\src\\main\\resources\\public");
    }
}
