package com.example.shoppingmallauth.controller;

import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.shoppingmall.common.dto.LoginDto;
import com.example.shoppingmall.common.lang.Result;
import com.example.shoppingmall.util.JwtUtils;
import com.example.shoppingmallauth.domain.CustomerInfo;
import com.example.shoppingmallauth.security.CustomerUserDetailsService;
import com.example.shoppingmallauth.service.CustomerInfoSerivce;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;

@RestController()
@RequestMapping("/account")
public class AccountController {
    @Resource
    CustomerInfoSerivce customerInfoSerivce;

    // @Resource
    // JwtUtils jwtUtils;

    @Resource
    AuthenticationManager authenticationManager;

    @Resource
    CustomerUserDetailsService customerUserDetailsService;

    // 注册
    @PostMapping("/register")
    public Result register(@RequestBody CustomerInfo customerInfo) {
        CustomerInfo res = customerInfoSerivce
                .getOne(Wrappers.<CustomerInfo>lambdaQuery().eq(CustomerInfo::getUsername, customerInfo.getUsername()));
        if (res != null) {
            return Result.fail(400, "用户名已存在");
        }
        customerInfoSerivce.save(customerInfo);
        return Result.success();
    }

    // 后台登录
    @PostMapping("/login")
    public Result login(@Validated @RequestBody LoginDto loginDto, HttpServletResponse response) {
        CustomerInfo user = customerInfoSerivce
                .getOne(new QueryWrapper<CustomerInfo>().eq("username", loginDto.getUsername()));
        Assert.notNull(user, "用户不存在");
        if (!user.getPassword().equals(loginDto.getPassword())) {
            return Result.fail("密码不正确");
        } else if (!user.getRole().equals(1)) {
            return Result.fail("权限不足");
        }

        // 生成JWT Token，与原Shiro实现保持一致
        String jwt = JwtUtils.generateToken(user.getCustomerId());
        response.setHeader("Authorization", jwt);
        response.setHeader("Access-Control-Expose-Headers", "Authorization");

        return Result.success(
                MapUtil.builder()
                        .put("id", user.getCustomerId())
                        .put("username", user.getUsername())
                        .put("customerName", user.getCustomerName())
                        .put("avatar", user.getAvatar())
                        .put("role", user.getRole())
                        .map());
    }

    // 前台登录
    @PostMapping("/logins")
    public Result logins(@Validated @RequestBody LoginDto loginDto, HttpServletResponse response) {
        CustomerInfo user = customerInfoSerivce
                .getOne(new QueryWrapper<CustomerInfo>().eq("username", loginDto.getUsername()));

        if (user == null) {
            return Result.fail("用户不存在或密码有误");
        }
        if (!user.getPassword().equals(loginDto.getPassword())) {
            return Result.fail("用户不存在或密码有误");
        }

        // 生成JWT Token，与原Shiro实现保持一致
        String jwt = JwtUtils.generateToken(user.getCustomerId());
        response.setHeader("Authorization", jwt);
        response.setHeader("Access-Control-Expose-Headers", "Authorization");

        return Result.success(MapUtil.builder()
                .put("id", user.getCustomerId())
                .put("username", user.getUsername())
                .put("customerName", user.getCustomerName())
                .put("avatar", user.getAvatar())
                .put("role", user.getRole())
                .map());
    }

    @GetMapping("/logout")
    @PreAuthorize("isAuthenticated()") // 替代原来的@RequiresAuthentication
    public Result logout() {
        SecurityContextHolder.clearContext(); // 清除Spring Security上下文
        return Result.success();
    }
}
