package com.animal.service.impl;

import com.animal.entity.Favorite;
import com.animal.entity.Pet;
import com.animal.mapper.FavoriteMapper;
import com.animal.service.FavoriteService;
import com.animal.service.PetService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteServiceImpl extends ServiceImpl<FavoriteMapper, Favorite> implements FavoriteService {

    @Autowired
    private PetService petService;

    //获取我的收藏列表
    @Override
    public List<Favorite> listByUserId(Long userId) {
        List<Favorite> list = list(new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getUserId, userId)
                .orderByDesc(Favorite::getCreateTime));
        for (Favorite favorite : list) {
            Pet pet = petService.getById(favorite.getPetId());
            favorite.setPet(pet);
        }
        return list;
    }

    //切换收藏状态
    @Override
    public boolean toggle(Long userId, Long petId) {
        Favorite exist = getOne(new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getUserId, userId)
                .eq(Favorite::getPetId, petId));
        if (exist != null) {
            removeById(exist.getId());
            return false;
        } else {
            Favorite favorite = new Favorite();
            favorite.setUserId(userId);
            favorite.setPetId(petId);
            save(favorite);
            return true;
        }
    }
}
