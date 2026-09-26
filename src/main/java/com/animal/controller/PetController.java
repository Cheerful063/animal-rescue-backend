package com.animal.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.animal.common.Result;
import com.animal.entity.Pet;
import com.animal.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 宠物信息控制器
 *
 * @author pet
 */
@RestController
@RequestMapping("/api/pet")
public class PetController {

    @Autowired
    private PetService petService;

    /**
     * 分页查询宠物
     */
    @GetMapping("/page")
    public Result<IPage<Pet>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer adoptionStatus,
            @RequestAttribute(value = "userId", required = false) Long userId) {
        IPage<Pet> pageResult = petService.pageQuery(page, size, name, categoryId, adoptionStatus, userId);
        return Result.success(pageResult);
    }

    /**
     * 获取宠物详情
     */
    @GetMapping("/detail/{id}")
    public Result<Pet> detail(
            @PathVariable Long id,
            @RequestAttribute(value = "userId", required = false) Long userId) {
        Pet pet = petService.getDetail(id, userId);
        return Result.success(pet);
    }

    /**
     * 新增宠物
     */
    @PostMapping
    public Result<Void> add(@RequestBody Pet pet) {
        petService.save(pet);
        return Result.success();
    }

    /**
     * 更新宠物
     */
    @PutMapping
    public Result<Void> update(@RequestBody Pet pet) {
        petService.updateById(pet);
        return Result.success();
    }

    /**
     * 删除宠物
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        petService.removeById(id);
        return Result.success();
    }
}
