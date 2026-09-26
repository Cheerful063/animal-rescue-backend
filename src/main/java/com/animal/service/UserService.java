package com.animal.service;

import com.animal.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

public interface UserService extends IService<User> {
    //登录
    Map<String, Object> login(String username, String password);

    //注册
    void register(User user);

    //更新用户信息
    void uploadProfile(User user);

    //修改密码
    void updatePassword(Long userId, String oldPassword, String newPassword);
}
