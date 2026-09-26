package com.animal.service.impl;

import com.animal.entity.Banner;
import com.animal.mapper.BannerMapper;
import com.animal.service.BannerService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 轮播图服务实现类
 *
 * @author gyy
 *
 */
@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    //获取启用的轮播图列表
    @Override
    public List<Banner> listEnabled() {
        return list(new QueryWrapper<Banner>()
                .eq("status", 1)
                .orderByAsc("sort"));
    }
}
