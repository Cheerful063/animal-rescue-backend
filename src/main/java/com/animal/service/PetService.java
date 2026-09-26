package com.animal.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.animal.entity.Pet;

/**
 * 宠物信息服务接口
 *
 * @author pet
 */
public interface PetService extends IService<Pet> {

    /**
     * 分页查询宠物
     *
     * @param page           页码
     * @param size           每页数量
     * @param name           名称
     * @param categoryId     分类ID
     * @param adoptionStatus 领养状态
     * @param userId         当前用户ID（用于判断收藏）
     * @return 分页结果
     */
    IPage<Pet> pageQuery(int page, int size, String name, Long categoryId, Integer adoptionStatus, Long userId);

    //获取宠物详情（增加浏览量）
    Pet getDetail(Long id, Long userId);

}
