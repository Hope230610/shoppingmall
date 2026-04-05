package com.example.shoppingmallauth;

import com.github.xiaoymin.knife4j.spring.annotations.EnableKnife4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement //开启注解方式的事务管理
@EnableCaching//开启注解方式的缓存管理
@EnableKnife4j
public class ShoppingmallAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShoppingmallAuthApplication.class, args);
	}

}
