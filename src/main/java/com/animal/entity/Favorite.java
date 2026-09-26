package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 收藏实体类
 *
 * @author gyy
 */
@Data
@TableName("t_favorite")
public class Favorite {

    //主键ID
    @TableId(type = IdType.AUTO)
    private Long id;
    //用户ID
    private Long userId;
    //宠物ID
    private Long petId;
    //收藏时间
    private LocalDateTime createTime;

    //宠物信息（非数据库字段）
    @TableField(exist = false)
    private Pet pet;
}
