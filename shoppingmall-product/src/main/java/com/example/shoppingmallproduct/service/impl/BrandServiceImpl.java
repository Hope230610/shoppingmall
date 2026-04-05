package com.example.shoppingmallproduct.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.shoppingmallproduct.domain.Brand;
import com.example.shoppingmallproduct.mapper.BrandMapper;
import com.example.shoppingmallproduct.service.BrandSerivce;

import org.springframework.stereotype.Service;

@Service
public class BrandServiceImpl extends ServiceImpl<BrandMapper, Brand> implements BrandSerivce {

}
