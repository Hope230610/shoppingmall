package com.example.shoppingmall.properties;


import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Slf4j
@Data
@Component
@ConfigurationProperties(prefix = "market.jwt")
@ConditionalOnClass(JwtConfigrationProperties.class)
public class JwtConfigrationProperties {
    private String secret;
    private long expire;
    private String header;
}
