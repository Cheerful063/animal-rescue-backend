package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.News;
import com.animal.service.NewsService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/news")
public class NewsController {
    @Autowired
    private NewsService newsService;

    //分页查询资讯
    @GetMapping("page")
    public Result<IPage<News>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title) {
        IPage<News> pageResult = newsService.pageQuery(page, size, title);
        return Result.success(pageResult);
    }

    //新增资讯
    @PostMapping
    public Result<Void> save(@RequestBody News news) {
        newsService.save(news);
        return Result.success();
    }

    //更新资讯
    @PutMapping
    public Result<Void> update(@RequestBody News news) {
        newsService.updateById(news);
        return Result.success();
    }

    //删除资讯
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        newsService.removeById(id);
        return Result.success();
    }

    //查询资讯详情
    @GetMapping("/detail/{id}")
    public Result<News> detail(@PathVariable Long id) {
        News news = newsService.getDetail(id);
        return Result.success(news);
    }
}
