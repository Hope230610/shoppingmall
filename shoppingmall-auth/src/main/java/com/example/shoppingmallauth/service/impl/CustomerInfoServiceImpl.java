package com.example.shoppingmallauth.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.shoppingmallauth.domain.CustomerInfo;
import com.example.shoppingmallauth.mapper.CustomerInfoMapper;
import com.example.shoppingmallauth.service.CustomerInfoSerivce;

@Service
public class CustomerInfoServiceImpl extends ServiceImpl<CustomerInfoMapper, CustomerInfo>
        implements CustomerInfoSerivce {

}
