package com.zhuyin.app.interceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.zhuyin.app.annotation.Token;
import com.zhuyin.app.util.TokenUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

/**
 * @author zhuyin
 */
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        //如果请求不指向我们的 controller 方法 直接放行
        if(!(handler instanceof HandlerMethod)){
            return true;
        }

        // 如果请求URL 指向的动作方法上没有标记 @Token注解, 直接放行
        Method method = ((HandlerMethod) handler).getMethod();
        if(!method.isAnnotationPresent(Token.class)){
            return true;
        }

        // 否则就进行 token 验证
        String token = request.getHeader("token");
        if(token == null || "".equals(token)){
            token = request.getParameter("token");
            if(token == null || "".equals(token)){
                throw  new RuntimeException("请求中未携带 token...");
            }
        }

        DecodedJWT verify = TokenUtil.verify(token);
        request.setAttribute("userId",verify.getClaim("userId").asInt());
        request.setAttribute("username",verify.getClaim("username").asString());
        return true;
    }
}
