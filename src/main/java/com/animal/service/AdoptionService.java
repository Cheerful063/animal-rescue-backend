package com.animal.service;

import com.animal.entity.Adoption;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AdoptionService extends IService<Adoption> {
    //分页查询领养申请
    IPage<Adoption> pageQuery(int page, int size, Integer status, Long userId);
    //提交领养申请
    void submit(Adoption adoption);
    //审核领养申请
    void audit(Long id, Integer status, String auditRemark);
}
