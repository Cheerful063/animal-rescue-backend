package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * @author gyy
 * */
@TableName("t_user")
@Data
public class User {
    //主键id
    @TableId(type = IdType.AUTO) //主键标识+数据库自增
    private Long id;
    //用户名
    private String username;
    //密码
    private String password;
    //昵称
    private String nickname;
    //头像
    private String avatar;
    //手机号
    private String phone;
    //电子邮箱
    private String email;
    //角色
    private String role;
    //状态
    private Integer status;
    //创建时间
    private LocalDateTime createTime;
}
