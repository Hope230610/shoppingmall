package com.example.shoppingmallproduct.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.shoppingmall.vo.ProductCategoryVO;
import com.example.shoppingmallproduct.domain.ProductCategory;

import java.util.List;

public interface ProductCategorySerivce extends IService<ProductCategory> {

    List<ProductCategoryVO> getAllProductCategoryVO();

}
