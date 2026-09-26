package com.animal.service;

import com.animal.entity.Banner;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 轮播图服务接口
 * @author gyy
 * */
public interface BannerService extends IService<Banner> {
    //获取启用的轮播图列表
    List<Banner> listEnabled();
}
