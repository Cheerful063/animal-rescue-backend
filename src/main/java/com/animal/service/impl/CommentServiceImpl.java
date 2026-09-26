package com.animal.service.impl;

import com.animal.entity.Comment;
import com.animal.entity.Pet;
import com.animal.entity.User;
import com.animal.mapper.CommentMapper;
import com.animal.service.CommentService;
import com.animal.service.PetService;
import com.animal.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Autowired
    private UserService userService;

    @Autowired
    private PetService petService;

    //获取评论列表
    @Override
    public List<Comment> listById(Long petId) {
        List<Comment> list = list(new LambdaQueryWrapper<Comment>()
                .eq(Comment::getPetId, petId)
                .orderByDesc(Comment::getCreateTime));
        for (Comment comment : list) {
            User user = userService.getById(comment.getUserId());
            if (user != null) {
                comment.setNickname(user.getNickname());
                comment.setAvatar(user.getAvatar());
            }
        }
        return list;
    }

    //添加评论
    @Override
    public void addComment(Comment comment) {
        save(comment);
    }

    //分页查询评论（管理端）
    @Override
    public IPage<Comment> pageQuery(int page, int size) {
        IPage<Comment> pageResult = page(
                new Page<>(page, size),
                new LambdaQueryWrapper<Comment>().orderByDesc(Comment::getCreateTime));
        for (Comment comment : pageResult.getRecords()) {
            User user = userService.getById(comment.getUserId());
            if (user != null) {
                comment.setNickname(user.getNickname());
            }
            Pet pet = petService.getById(comment.getPetId());
            if (pet != null) {
                comment.setPetName(pet.getName());
            }
        }
        return pageResult;
    }
}
