package com.animal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 资讯公告实体类
 *
 * @author pet
 */
@Data
@TableName("t_news")
public class News {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 标题 */
    private String title;
    /** 封面 */
    private String cover;
    /** 内容 */
    private String content;
    /** 浏览量 */
    private Integer viewCount;
    /** 发布时间 */
    private LocalDateTime createTime;
}
