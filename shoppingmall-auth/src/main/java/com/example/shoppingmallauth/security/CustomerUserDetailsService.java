package com.example.shoppingmallauth.security;

import com.example.shoppingmallauth.domain.CustomerInfo;
import com.example.shoppingmallauth.service.CustomerInfoSerivce;
import jakarta.annotation.Resource;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    @Resource
    private final CustomerInfoSerivce customerInfoSerivce;

    public CustomerUserDetailsService(CustomerInfoSerivce customerInfoSerivce) {
        this.customerInfoSerivce = customerInfoSerivce;
    }

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        // 这里的userId实际上是customerId，与原Shiro实现保持一致
        CustomerInfo customerInfo = customerInfoSerivce.getById(Long.parseLong(userId));
        
        if (customerInfo == null) {
            throw new UsernameNotFoundException("用户不存在");
        }
        
        if (customerInfo.getRole() == -1) {
            throw new UsernameNotFoundException("账户已被锁定");
        }
        
        // 根据角色设置权限
        String role = customerInfo.getRole() == 1 ? "ROLE_ADMIN" : "ROLE_USER";
        
        return new User(
                customerInfo.getCustomerId().toString(),
                customerInfo.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }
    
    // 添加一个方法用于通过ID获取完整的CustomerInfo对象
    public CustomerInfo getCustomerInfoById(Long customerId) {
        return customerInfoSerivce.getById(customerId);
    }
}