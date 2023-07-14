package com.zhuyin.app.config;

import com.zhuyin.app.interceptor.CorsInterceptor;
import com.zhuyin.app.interceptor.TokenInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author zhuyin
 * 用来配置 拦截规则
 * 拦截 满足 "/api/**" 的请求
 * 除了 登录和注册 的请求 : 因为这个操作就是为了去获取 token的
 */
@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        //跨域拦截器要放在所有的拦截器之前
        registry.addInterceptor(new CorsInterceptor())
                .addPathPatterns("/**");
        // 这个是 Token 拦截器的配置, addInterceptor(拦截器类) 加入到拦截器链中
        registry.addInterceptor(new TokenInterceptor())
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/user/login","/api/user/register");
    }
}
