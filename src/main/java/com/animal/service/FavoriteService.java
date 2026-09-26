package com.animal.service;

import com.animal.entity.Favorite;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface FavoriteService extends IService<Favorite> {
    //获取我的收藏列表
    List<Favorite> listByUserId(Long userId);

    //切换收藏状态
    boolean toggle(Long userId, Long petId);
}
