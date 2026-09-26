package com.animal.controller;

import com.animal.common.Result;
import com.animal.entity.Adoption;
import com.animal.service.AdoptionService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/adoption")
public class AdoptionController {

    @Autowired
    private AdoptionService adoptionService;

    //提交领养申请
    @PostMapping
    public Result<Void> submit(@RequestAttribute("userId") Long userId, @RequestBody Adoption adoption) {
        adoption.setUserId(userId);
        adoptionService.submit(adoption);
        return Result.success();
    }

    //审核领养申请
    @PutMapping("/audit/{id}")
    public Result<Void> audit(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        // 从请求体取出审核状态（通过/驳回）
        Integer status = (Integer) params.get("status");
        // 取出审核备注
        String auditRemark = (String) params.get("auditRemark");
        // 调用业务层审核方法，传入：领养申请ID、审核状态、审核备注
        adoptionService.audit(id, status, auditRemark);
        return Result.success();
    }

    //todo分页查询领养申请 ？？？？
    @GetMapping("/page")
    public Result<IPage<Adoption>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestAttribute(value = "userId", required = false) Long userId,
            @RequestAttribute(value = "role", required = false) String role) {
        Long queryUserId = "admin".equals(role) ? null : userId;

        IPage<Adoption> pageResult = adoptionService.pageQuery(page, size, status, queryUserId);
        return Result.success(pageResult);
    }

    //删除领养申请
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        adoptionService.removeById(id);
        return Result.success();
    }



}
