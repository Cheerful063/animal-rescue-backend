package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 宠物 实体类
 * @author gyy
 * */

@Data
@TableName("t_pet")
public class Pet {
    //主键id
    @TableId(type = IdType.AUTO) //主键标识+数据库自增
    private Long id;
    //宠物名称
    private String name;
    //分类id
    private Long categoryId;
    //品种
    private String breed;
    //性别
    private String gender;
    //年龄
    private String age;
    //图片
    private String image;
    //健康状况
    private String healthStatus;
    //描述
    private String description;
    //领养状态
    private Integer adoptionStatus;
    //浏览量
    private Integer viewCount;
    //创建时间
    private LocalDateTime createTime;


    //分类名称(非数据库字段)
    @TableField(exist = false)
    private String categoryName;

    //是否收藏(非数据库字段)
    @TableField(exist = false)
    private Boolean favorited;

}
