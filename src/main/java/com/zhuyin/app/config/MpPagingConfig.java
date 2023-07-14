package com.zhuyin.app.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhuyin
 */
@Configuration
public class MpPagingConfig {
    /***
     * 分页插件
     * @return 分页拦截器
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {

        // 创建MP拦截器实例
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();

        // 创建一个MySQL分页的内置拦截器实例并加入到MP拦截器中
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }

}