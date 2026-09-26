package com.animal.service.impl;

import com.animal.common.BusinessException;
import com.animal.entity.User;
import com.animal.mapper.UserMapper;
import com.animal.service.UserService;
import com.animal.utils.JwtUtil;
import com.animal.utils.Md5Util;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private JwtUtil jwtUtil;

    //登录
    @Override
    public Map<String, Object> login(String username, String password) {
        User user = getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null) {
            throw new BusinessException("用户不存在！");
        }
        // 前端明文密码MD5加密后和库中对比
        //todo 部署时候打开md5的判断注释
        String encryptPwd = Md5Util.md5(password);
        if (!password.equals(user.getPassword())) {
            throw new BusinessException("账号或密码错误，请检查后重试！");
        }
/*        if (!encryptPwd.equals(user.getPassword())) {
            throw new BusinessException("账号或密码错误，请检查后重试！");
        }*/
        if (user.getStatus() != 1) {
            throw new BusinessException("账号已被禁用");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());

        //返回给前端的用户对象里清除密码，防止密码泄露
        user.setPassword(null);

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        return result;
    }

    //注册
    @Override
    public void register(User user) {
        long count = count(new LambdaQueryWrapper<User>().eq(User::getUsername, user.getUsername()));
        if (count > 0) {
            throw new BusinessException("用户名已存在");
        }
        user.setRole("user");
        user.setStatus(1);
        // 昵称为空，就默认和用户名一样
        if (user.getNickname() == null || user.getNickname().isEmpty()) {
            user.setNickname(user.getUsername());
        }
        //todo 打开md5

/*        //MD5加密密码
        String rawPwd = user.getPassword();
        String md5Pwd = Md5Util.md5(rawPwd);
        user.setPassword(md5Pwd);*/
        save(user);
    }

    //更新个人信息
    @Override
    public void uploadProfile(User user) {
        User exist = getById(user.getId());
        if (exist == null) {
            throw new BusinessException("用户不存在");
        }
        exist.setNickname(user.getNickname());
        exist.setPhone(user.getPhone());
        exist.setEmail(user.getEmail());
        exist.setAvatar(user.getAvatar());
        updateById(exist);
    }

    //修改密码
    @Override
    public void updatePassword(Long userId, String oldPassword, String newPassword) {
        User exist = getById(userId);
        if (exist == null) {
            throw new BusinessException("用户不存在");
        }
        if (!oldPassword.equals(exist.getPassword())) {
            throw new BusinessException("原密码错误");
        }
        if (newPassword == null || newPassword.isEmpty()) {
            throw new BusinessException("新密码不能为空");
        }
        exist.setPassword(newPassword);
        updateById(exist);
    }
}
