package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.PetCategory;
import com.animal.service.PetCategoryService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class PetCategoryController {

    @Autowired
    private PetCategoryService petCategoryService;

    //获取分类列表
    @GetMapping("/list")
    public Result<List<PetCategory>> getAllPetCategories() {
        return Result.success(petCategoryService.listWithCount());
    }

    //分页查询分类
    @GetMapping("/page")
    public Result<IPage<PetCategory>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        IPage<PetCategory> pageResult = petCategoryService.page(new Page<>(page, size), null);
        return Result.success(pageResult);
    }

    //新增分类
    @PostMapping
    public Result<Void> save(@RequestBody PetCategory category) {
        petCategoryService.save(category);
        return Result.success();
    }

    //更新分类
    @PutMapping
    public Result<Void> update(@RequestBody PetCategory category) {
        petCategoryService.updateById(category);
        return Result.success();
    }

    //删除分类
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        petCategoryService.removeById(id);
        return Result.success();
    }


}
