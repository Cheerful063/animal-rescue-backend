package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.User;
import com.animal.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    //分页查询用户
    @GetMapping("/page")
    public Result<IPage<User>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "1") int size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String role) {
        // 构建MyBatis-Plus Lambda条件构造器，不用写数据库字段名，  防写错
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        // 如果username不为空，添加模糊查询条件：username like '%xxx%'
        if (StringUtils.hasText(username)) {
            wrapper.like(User::getUsername, username);
        }
        // 如果role不为空，添加等值查询：role = xxx
        if (StringUtils.hasText(role)) {
            wrapper.eq(User::getRole, role);
        }
        // 按创建时间倒序排序，最新的数据排在前面
        wrapper.orderByDesc(User::getId);
        // 分页查询：Page(page,size)是分页对象，传入页码、每页条数
        IPage<User> pageResult = userService.page(new Page<>(page, size), wrapper);
        // 遍历查到的用户列表，**清空密码字段**，防止密码返回前端泄露
        for (User u : pageResult.getRecords()) {
            u.setPassword(null);
        }
        // 返回统一封装的成功结果，里面包含分页信息（总条数、总页数、当前页数据）
        return Result.success(pageResult);
    }


    //更新用户状态
    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        User user = userService.getById(id);
        user.setStatus(status);
        userService.updateById(user);
        return Result.success();


    }


    //删除用户
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.removeById(id);
        return Result.success();

    }
}
