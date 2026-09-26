package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 领养申请 实体类
 * @author gyy
 * */


@Data
@TableName("t_adoption")
public class Adoption {

    //主键id
    @TableId(type = IdType.AUTO)
    private Long id;
    //用户Id
    private Long userId;
    //宠物id
    private Long petId;
    //申请理由
    private String reason;
    //联系方式
    private String contact;
    //状态
    private Integer status;
    //审核备注
    private String auditRemark;
    //申请时间
    private LocalDateTime createTime;
    //审核时间
    private LocalDateTime auditTime;

    //用户名(非数据库字段)
    @TableField(exist = false)
    private String username;
    //用户昵称(非数据库字段)
    @TableField(exist = false)
    private String nickname;
    //宠物名称(非数据库字段)
    @TableField(exist = false)
    private String petName;
    //宠物图片(非数据库字段)
    @TableField(exist = false)
    private String petImage;
}
