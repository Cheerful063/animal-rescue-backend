package com.animal.controller;

import com.animal.common.BusinessException;
import com.animal.common.Result;
import com.animal.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private StatsService statsService;


    //获取后台统计数据
    @GetMapping("/stats")
    public Result<Map<String, Object>> stats(@RequestAttribute("role") String role) {
        if (!"admin".equals(role)) {
            throw new BusinessException(403, "您无权访问！");
        }
        return Result.success(statsService.getAdminStats());
    }

}
