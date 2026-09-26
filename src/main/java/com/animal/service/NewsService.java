package com.animal.service;

import com.animal.entity.News;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface NewsService extends IService<News> {
    //分页查询资讯
    IPage<News> pageQuery(int page, int size, String title);
    //查询资讯详情
    News getDetail(Long id);
}
