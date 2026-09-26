package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.Favorite;
import com.animal.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    //获取我的收藏列表
    @GetMapping("/my")
    public Result<List<Favorite>> myFavorites(@RequestAttribute("userId") Long userId) {
        return Result.success(favoriteService.listByUserId(userId));
    }

    /**
     * 切换收藏状态
     */
    @PostMapping("/toggle/{petId}")
    public Result<Map<String, Object>> toggle(@RequestAttribute("userId") Long userId, @PathVariable Long petId) {
        boolean favorited = favoriteService.toggle(userId, petId);
        Map<String, Object> result = new HashMap<>();
        result.put("favorited", favorited);
        return Result.success(result);
    }
}
