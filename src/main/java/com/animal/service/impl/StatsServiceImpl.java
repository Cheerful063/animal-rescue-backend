package com.animal.service.impl;

import com.animal.entity.Adoption;
import com.animal.entity.Pet;
import com.animal.entity.PetCategory;
import com.animal.entity.User;
import com.animal.mapper.*;
import com.animal.service.StatsService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatsServiceImpl implements StatsService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PetMapper petMapper;
    @Autowired
    private AdoptionMapper adoptionMapper;
    @Autowired
    private PetCategoryMapper petCategoryMapper;
    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private NewsMapper newsMapper;


    //获取后台统计数据
    @Override
    public Map<String, Object> getAdminStats() {
        Map<String, Object> result = new HashMap<>();

        //todo 总量
        Map<String, Object> cards = new HashMap<>();
        cards.put("userCount", userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getRole, "user")));
        cards.put("petCount", petMapper.selectCount(null));
        cards.put("adoptionCount", adoptionMapper.selectCount(null));
        cards.put("newsCount", newsMapper.selectCount(null));
        cards.put("commentCount", commentMapper.selectCount(null));
        cards.put("pendingAdoption", adoptionMapper.selectCount(new LambdaQueryWrapper<Adoption>().eq(Adoption::getStatus, 0)));
        result.put("cards", cards);
        //todo 宠物分类占比 ???
        List<PetCategory> categories = petCategoryMapper.selectList(null);
        List<Map<String, Object>> categoryStats = new ArrayList<>();
        for (PetCategory category : categories) {
            long count = petMapper.selectCount(new LambdaQueryWrapper<Pet>().eq(Pet::getCategoryId, category.getId()));
            Map<String, Object> item = new HashMap<>();
            item.put("name", category.getName());
            item.put("value", count);
            categoryStats.add(item);
        }
        result.put("categoryStats", categoryStats);

        //todo 领养申请统计 ??
        List<Map<String, Object>> adoptionStatusStats = new ArrayList<>();
        String[] statusNames = {"待审核", "已通过", "已驳回"};
        for (int i = 0; i < 3; i++) {
            long count = adoptionMapper.selectCount(new LambdaQueryWrapper<Adoption>().eq(Adoption::getStatus, i));
            Map<String, Object> item = new HashMap<>();
            item.put("name", statusNames[i]);
            item.put("value", count);
            adoptionStatusStats.add(item);
        }
        result.put("adoptionStatusStats", adoptionStatusStats);
        // todo 近7天领养申请趋势???
        List<String> dates = new ArrayList<>();
        List<Long> counts = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            LocalDateTime start = date.atStartOfDay();
            LocalDateTime end = date.plusDays(1).atStartOfDay();
            long count = adoptionMapper.selectCount(new LambdaQueryWrapper<Adoption>()
                    .ge(Adoption::getCreateTime, start)
                    .lt(Adoption::getCreateTime, end));
            dates.add(date.format(formatter));
            counts.add(count);
        }
        Map<String, Object> trend = new HashMap<>();
        trend.put("dates", dates);
        trend.put("counts", counts);
        result.put("adoptionTrend", trend);

        //todo 宠物领养状态???

        List<Map<String, Object>> petStatusStats = new ArrayList<>();
        String[] petStatusNames = {"待领养", "已领养", "审核中"};
        for (int i = 0; i < 3; i++) {
            long count = petMapper.selectCount(new LambdaQueryWrapper<Pet>().eq(Pet::getAdoptionStatus, i));
            Map<String, Object> item = new HashMap<>();
            item.put("name", petStatusNames[i]);
            item.put("value", count);
            petStatusStats.add(item);
        }
        result.put("petStatusStats", petStatusStats);

        return result;
    }
}
