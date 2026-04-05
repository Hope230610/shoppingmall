package com.example.shoppingmallproduct.controller;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import com.example.shoppingmall.common.lang.Result;
import com.example.shoppingmallproduct.domain.Brand;
import com.example.shoppingmallproduct.service.BrandSerivce;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/brand")
public class BrandController {

    @Resource
    BrandSerivce brandSerivce;

    @GetMapping("/find")
    public Result find() {
        List<Brand> list = brandSerivce.list();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result findBId(@PathVariable Integer id) {
        List<Brand> list = brandSerivce.list(
                Wrappers.<Brand>lambdaQuery().eq(Brand::getOneCategoryId, id).or().eq(Brand::getTwoCategoryId, id));
        return Result.success(list);
    }

}
