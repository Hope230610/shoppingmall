package com.example.shoppingmallproduct.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.shoppingmallproduct.domain.Comment;

import com.example.shoppingmallproduct.mapper.CommentMapper;
import com.example.shoppingmallproduct.service.CommentSerivce;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentSerivce {

}
