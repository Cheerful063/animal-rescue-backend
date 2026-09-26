package com.animal.service.impl;

import com.animal.entity.Pet;
import com.animal.entity.PetCategory;
import com.animal.mapper.PetCategoryMapper;
import com.animal.mapper.PetMapper;
import com.animal.service.PetCategoryService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.baomidou.mybatisplus.extension.toolkit.Db.list;

@Service
public class PetCategoryServiceImpl extends ServiceImpl<PetCategoryMapper, PetCategory> implements PetCategoryService {


    @Autowired
    private PetMapper petMapper;


    //获取分类列表 （列表中显示同类型的数量）
    @Override
    public List<PetCategory> listWithCount() {
        List<PetCategory> list = list(new LambdaQueryWrapper<PetCategory>().orderByAsc(PetCategory::getSort));
        // todo ?????
        for (PetCategory category : list) {
            long count = petMapper.selectCount(new LambdaQueryWrapper<Pet>().eq(Pet::getCategoryId, category.getId()));
            category.setPetCount((int) count);
        }

        return list;
    }
}
