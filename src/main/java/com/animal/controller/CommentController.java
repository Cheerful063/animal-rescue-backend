package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.Comment;
import com.animal.service.CommentService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论留言控制器
 *
 * @author gyy
 *
 *
 */
@RestController
@RequestMapping("/api/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    //获取评论列表
    @GetMapping("/list/{petId}")
    public Result<List<Comment>> list(@PathVariable Long petId) {
        List<Comment> comments = commentService.listById(petId);
        return Result.success(comments);

    }

    //添加评论
    @PostMapping
    public Result<Void> add(@RequestAttribute("userId") Long userId, @RequestBody Comment comment) {
        comment.setUserId(userId);
        commentService.addComment(comment);
        return Result.success();
    }

    //删除评论
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.removeById(id);
        return Result.success();
    }

    //分页查询评论（管理端）
    @GetMapping("/page")
    public Result<IPage<Comment>> page(@RequestParam(defaultValue = "1") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return Result.success(commentService.pageQuery(page, size));
    }
}
