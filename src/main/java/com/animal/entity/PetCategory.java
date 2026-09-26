package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 宠物分类实体类
 *
 * @author gyy
 */
@Data
@TableName("t_pet_category")
public class PetCategory {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 分类名称 */
    private String name;
    /** 分类描述 */
    private String description;
    /** 排序 */
    private Integer sort;
    /** 创建时间 */
    private LocalDateTime createTime;

    /** 该分类下宠物数量（非数据库字段） */
    @TableField(exist = false)
    private Integer petCount;
}
