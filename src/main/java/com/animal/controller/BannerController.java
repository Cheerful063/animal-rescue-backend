package com.animal.controller;


import com.animal.common.Result;
import com.animal.entity.Banner;
import com.animal.service.BannerService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 轮播图控制器
 *
 * @author gyy
 *
 */
@RestController
@RequestMapping("/api/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    //获取启用的轮播图列表
    @GetMapping("/list")
    public Result<List<Banner>> list() {
        return Result.success(bannerService.listEnabled());
    }

    //分页查询轮播图
    @GetMapping("/page")
    public Result<IPage<Banner>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        IPage<Banner> pageResult = bannerService.page(new Page<>(page, size), null);
        return Result.success(pageResult);
    }

    //新增轮播图
    @PostMapping
    public Result<Void> add(@RequestBody Banner banner) {
        bannerService.save(banner);
        return Result.success();
    }

    //更新轮播图
    @PutMapping
    public Result<Void> update(@RequestBody Banner banner) {
        bannerService.updateById(banner);
        return Result.success();
    }

    //删除轮播图
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        bannerService.removeById(id);
        return Result.success();
    }
}
