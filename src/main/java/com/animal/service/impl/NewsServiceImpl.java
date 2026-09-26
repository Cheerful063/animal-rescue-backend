package com.animal.service.impl;

import com.animal.common.BusinessException;
import com.animal.entity.News;
import com.animal.mapper.NewsMapper;
import com.animal.service.NewsService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import static com.baomidou.mybatisplus.extension.toolkit.Db.page;

@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, News> implements NewsService {
    //分页查询资讯
    @Override
    public IPage<News> pageQuery(int page, int size, String title) {
        // 构建MyBatis-Plus条件构造器
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();
//        LambdaQueryWrapper<News> wrapper = Wrappers.lambdaQuery(News.class);
        // 判断title不为空、不是空白字符串
        if (StringUtils.hasText(title)) {
            // 模糊查询：title LIKE '%传入的值%'
            wrapper.like(News::getTitle, title);
        }
        // 根据创建时间倒序（最新的排在前面）
        wrapper.orderByDesc(News::getCreateTime);
        // 分页查询：Page(page,size)构建分页参数，wrapper是查询条件
        return page(new Page<>(page, size), wrapper);
    }


    //查询资讯详情
    @Override
    public News getDetail(Long id) {
        News news = getById(id);
        if (news == null) {
            throw new BusinessException("资讯不存在！");
        }

        news.setViewCount(news.getViewCount() + 1);
        updateById(news);
        return news;
    }
}
