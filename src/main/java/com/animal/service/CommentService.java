package com.animal.service;

import com.animal.entity.Comment;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface CommentService extends IService<Comment> {
    //获取评论列表
    List<Comment> listById(Long petId);
    //添加评论
    void addComment(Comment comment);
    //分页查询评论（管理端）
    IPage<Comment> pageQuery(int page, int size);
}
