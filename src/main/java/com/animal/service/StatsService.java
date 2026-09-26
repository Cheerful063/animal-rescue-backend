package com.animal.service;

import java.util.Map;

public interface StatsService {
    //获取后台统计数据
    Map<String, Object> getAdminStats();
}
