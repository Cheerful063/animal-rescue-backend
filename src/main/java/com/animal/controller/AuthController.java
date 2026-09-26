package com.animal.controller;

import com.animal.common.BusinessException;
import com.animal.common.Result;
import com.animal.entity.User;
import com.animal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    //登录
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> parms) {
        String username = parms.get("username");
        String password = parms.get("password");
        Map<String, Object> data = userService.login(username, password);
        return Result.success(data);
    }

    //获取当前用户信息
    @GetMapping("/info")
    public Result<User> info(@RequestAttribute("userId") Long userId) {
        User user = userService.getById(userId);
        user.setPassword(null);
        return Result.success(user);
    }

    //更新个人信息
    @PutMapping("/profile")
    public Result<Void> uploadProfile(@RequestAttribute("userId") Long userId, @RequestBody User user) {
        user.setId(userId);
        userService.uploadProfile(user);
        return Result.success();
    }

    //注册
    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        userService.register(user);
        return Result.success();
    }

    //修改密码
    @PutMapping("/password")
    public Result<Void> updatePassword(@RequestAttribute("userId") Long userId, @RequestBody Map<String, String> params) {

        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");
        String confirmPassword = params.get("confirmPassword");
        if (oldPassword == null || newPassword == null || confirmPassword == null) {
            throw new BusinessException("请填写完整密码信息");
        }
        if (!newPassword.equals(confirmPassword)) {
            throw new BusinessException("两次输入的新密码不一致");
        }
        userService.updatePassword(userId, oldPassword, newPassword);
        return Result.success();
    }

}
