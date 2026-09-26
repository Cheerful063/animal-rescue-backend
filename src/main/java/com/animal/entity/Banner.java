package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 轮播图实体类
 *
 * @author gyy
 */
@Data
@TableName("t_banner")
public class Banner {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 标题 */
    private String title;
    /** 图片 */
    private String image;
    /** 跳转链接 */
    private String linkUrl;
    /** 排序 */
    private Integer sort;
    /** 状态 */
    private Integer status;
    /** 创建时间 */
    private LocalDateTime createTime;
}
