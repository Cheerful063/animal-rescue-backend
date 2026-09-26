package com.animal.service;

import com.animal.entity.PetCategory;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PetCategoryService extends IService<PetCategory> {
    //获取分类列表
    List<PetCategory> listWithCount();
}
