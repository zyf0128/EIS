package com.zhuyin.app.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @author zhuyin
 * 开启 swagger
 */
@Configuration
@EnableSwagger2
@PropertySource("application.properties")
public class SwaggerConfig {
    /**
     * 读取源文件中的特定值
     */
    @Value("${server.port}")
    private int port;

    public ApiInfo getSwaggerInfo(){
        ApiInfo build = new ApiInfoBuilder()
                .title("就业信息管理系统接口文档")
                .description("我的毕业设计, 主要用来帮助我们的学校老师整理, 管理了解,我们的就业情况, 帮助学生及时的了解 招聘信息, 市场情况; 帮助企业快速的发布招聘信息..")
                .version("1.0.1")
                .contact(new Contact("zhuyin", "http://localhost:8081", "zhuyin_dsw@163.com"))
                .build();
        return build;
    }
    /**
     * 用于分组
     */
    @Bean
    public Docket docketA(){
        if(this.port == 5257){
            return new Docket(DocumentationType.SWAGGER_2)
                    .groupName("docket-a")
                    .apiInfo(getSwaggerInfo())
                    .select().apis(RequestHandlerSelectors.basePackage("com.zhuyin.app.controller"))
                    .paths(PathSelectors.ant("/api/**"))
                    .build();
        }
       return new Docket(DocumentationType.SWAGGER_2);
    }










}
