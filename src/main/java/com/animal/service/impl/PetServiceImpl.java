package com.animal.service.impl;

import com.animal.mapper.FavoriteMapper;
import com.animal.mapper.PetMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.animal.common.BusinessException;
import com.animal.entity.Favorite;
import com.animal.entity.Pet;
import com.animal.entity.PetCategory;
import com.animal.service.PetCategoryService;
import com.animal.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 宠物信息服务实现类
 *
 * @author pet
 */
@Service
public class PetServiceImpl extends ServiceImpl<PetMapper, Pet> implements PetService {

    @Autowired
    private PetCategoryService petCategoryService;


    @Autowired
    private FavoriteMapper favoriteMapper;


    /**
     * 分页查询宠物
     */
    @Override
    public IPage<Pet> pageQuery(int page, int size, String name, Long categoryId, Integer adoptionStatus, Long userId) {
        LambdaQueryWrapper<Pet> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like(Pet::getName, name);
        }
        if (categoryId != null) {
            wrapper.eq(Pet::getCategoryId, categoryId);
        }
        if (adoptionStatus != null) {
            wrapper.eq(Pet::getAdoptionStatus, adoptionStatus);
        }
        wrapper.orderByDesc(Pet::getCreateTime);

        IPage<Pet> pageResult = page(new Page<>(page, size), wrapper);
        for (Pet pet : pageResult.getRecords()) {
            fillExtraInfo(pet, userId);
        }

        return pageResult;

    }


    //获取宠物详情
    @Override
    public Pet getDetail(Long id, Long userId) {
        Pet pet = getById(id);
        if(pet == null){
            throw new BusinessException("该宠物不存在！");
        }
        pet.setViewCount(pet.getViewCount() + 1);
        updateById(pet);
        fillExtraInfo(pet, userId);
        return pet;
    }

    //填充分类名称和收藏状态
    private void fillExtraInfo(Pet pet, Long userId) {
        PetCategory category = petCategoryService.getById(pet.getCategoryId());
        if (category != null) {
            pet.setCategoryName(category.getName());
        }
        if (userId != null) {
            //todo 收藏状态 ???
            long count = favoriteMapper.selectCount(new LambdaQueryWrapper<Favorite>()
                    .eq(Favorite::getUserId, userId)
                    .eq(Favorite::getPetId, pet.getId()));
            pet.setFavorited(count > 0);
        }else {
            pet.setFavorited(false);
        }
    }

}
