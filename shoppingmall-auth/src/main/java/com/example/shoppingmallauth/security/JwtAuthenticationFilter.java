package com.example.shoppingmallauth.security;

import com.example.shoppingmall.common.lang.Result;
import com.example.shoppingmall.util.JwtUtils;
import cn.hutool.json.JSONUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

//    private final JwtUtils jwtUtils;
    private final UserDetailsService userDetailsService;

//    public JwtAuthenticationFilter(JwtUtils jwtUtils, UserDetailsService userDetailsService) {
//        this.jwtUtils = jwtUtils;
//        this.userDetailsService = userDetailsService;
//    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            String token = getTokenFromRequest(request);

            if (StringUtils.hasText(token)) {
                Claims claims = JwtUtils.getClaimByToken(token);

                if (claims != null && !JwtUtils.isTokenExpired(claims.getExpiration())) {
                    String userId = claims.getSubject();
                    UserDetails userDetails = userDetailsService.loadUserByUsername(userId);

                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            handleAuthenticationException(response, e.getMessage());
        }
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        // 从Authorization头获取token
        return request.getHeader("Authorization");
    }

    private void handleAuthenticationException(HttpServletResponse response, String message) throws IOException {
        // 错误响应格式
        response.setContentType("application/json;charset=utf-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        Result r = Result.fail(message);
        String json = JSONUtil.toJsonStr(r);
        response.getWriter().print(json);
    }
}
