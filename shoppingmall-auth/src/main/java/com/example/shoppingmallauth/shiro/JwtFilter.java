//package com.example.shoppingmallauth.shiro;
//
//import cn.hutool.json.JSONUtil;
//import com.example.shoppingmall.common.lang.Result;
//import com.example.shoppingmall.util.JwtUtils;
//import io.jsonwebtoken.Claims;
//import jakarta.annotation.Resource;
//import org.apache.shiro.authc.AuthenticationException;
//import org.apache.shiro.authc.AuthenticationToken;
//import org.apache.shiro.authc.ExpiredCredentialsException;
////import org.apache.shiro.web.filter.authc.AuthenticatingFilter;
//import org.apache.shiro.web.filter.authc.AuthenticatingFilter;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.util.StringUtils;
//import org.springframework.web.bind.annotation.RequestMethod;
//
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//import static com.baomidou.mybatisplus.extension.ddl.DdlScriptErrorHandler.PrintlnLogErrorHandler.log;
//
//@Component
//public class JwtFilter extends AuthenticatingFilter {
//
//    @Resource
//    JwtUtils jwtUtils;
//
//    @Override
//    protected AuthenticationToken createToken(ServletRequest servletRequest, ServletResponse servletResponse)
//            throws Exception {
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        String jwt = request.getHeader("Authorization");
//        if (StringUtils.isEmpty(jwt)) {
//            return null;
//        }
//        return new JwtToken(jwt);
//    }
//
//    @Override
//    protected boolean onAccessDenied(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        String token = request.getHeader("Authorization");
//        if (StringUtils.isEmpty(token)) {
//            throw new AuthenticationException("未提供 Token");
//        }
//
//        Claims claim = jwtUtils.getClaimByToken(token);
//        if (claim == null || jwtUtils.isTokenExpired(claim.getExpiration())) {
//            throw new ExpiredCredentialsException("Token 已失效");
//        }
//
//        return executeLogin(servletRequest, servletResponse);
//    }
//
//    @Override
//    protected boolean onLoginFailure(AuthenticationToken token, AuthenticationException e, ServletRequest request,
//            ServletResponse response) {
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
//        httpResponse.setContentType("application/json;charset=utf-8");
//        try {
//            Result r = Result.fail(e.getMessage());
//            String json = JSONUtil.toJsonStr(r);
//            httpResponse.getWriter().print(json);
//        } catch (IOException e1) {
//            log.error("返回响应失败", e1);
//        }
//        return false;
//    }
//
//    @Override
//    protected boolean preHandle(ServletRequest request, ServletResponse response) throws Exception {
//        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
//        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
//        httpServletResponse.setHeader("Access-Control-Allow-Origin", httpServletRequest.getHeader("Origin"));
//        httpServletResponse.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS,PUT,DELETE");
//        httpServletResponse.setHeader("Access-Control-Allow-Headers",
//                httpServletRequest.getHeader("Access-Control-Request-Headers"));
//        if (httpServletRequest.getMethod().equals(RequestMethod.OPTIONS.name())) {
//            httpServletResponse.setStatus(HttpStatus.OK.value());
//            return false;
//        }
//        return super.preHandle(request, response);
//    }
//
//}
//
//
//
//
//// public class JwtFilter{
//
//
//
//// }