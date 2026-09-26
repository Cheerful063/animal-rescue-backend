package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论留言实体类
 *
 * @author gyy
 */
@Data
@TableName("t_comment")
public class Comment {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 用户ID */
    private Long userId;
    /** 宠物ID */
    private Long petId;
    /** 评论内容 */
    private String content;
    /** 评论时间 */
    private LocalDateTime createTime;

    /** 用户昵称（非数据库字段） */
    @TableField(exist = false)
    private String nickname;
    /** 用户头像（非数据库字段） */
    @TableField(exist = false)
    private String avatar;
    /** 宠物名称（非数据库字段） */
    @TableField(exist = false)
    private String petName;
}
