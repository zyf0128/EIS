package com.zhuyin.app;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author zhuyin
 * @author zhuyin4
 */
@Slf4j
@SpringBootApplication
@MapperScan("com.zhuyin.app.mapper")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class,args);
        log.info("就业信息管理系统 启动成功....");
    }

}
