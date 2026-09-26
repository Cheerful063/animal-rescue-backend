package com.animal.service.impl;

import com.animal.common.BusinessException;
import com.animal.entity.Adoption;
import com.animal.entity.Pet;
import com.animal.entity.User;
import com.animal.mapper.AdoptionMapper;
import com.animal.service.AdoptionService;
import com.animal.service.PetService;
import com.animal.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AdoptionServiceImpl extends ServiceImpl<AdoptionMapper, Adoption> implements AdoptionService {
    @Autowired
    private UserService userService;

    @Autowired
    private PetService petService;

    //分页查询领养申请
    @Override
    public IPage<Adoption> pageQuery(int page, int size, Integer status, Long userId) {
        LambdaQueryWrapper<Adoption> wrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            wrapper.eq(Adoption::getStatus, status);
        }
        if (userId != null) {
            wrapper.eq(Adoption::getUserId, userId);
        }
        wrapper.orderByDesc(Adoption::getCreateTime);

        IPage<Adoption> pageResult = page(new Page<>(page, size), wrapper);
        // todo ????
        for (Adoption adoption : pageResult.getRecords()) {
            User user = userService.getById(adoption.getUserId());
            if (user != null) {
                adoption.setUsername(user.getUsername());
                adoption.setNickname(user.getNickname());
            }
            Pet pet = petService.getById(adoption.getPetId());
            if (pet != null) {
                adoption.setPetName(pet.getName());
                adoption.setPetImage(pet.getImage());
            }
        }

        return pageResult;
    }


    //提交领养申请
    @Override
    public void submit(Adoption adoption) {
        Pet pet = petService.getById(adoption.getPetId());
        if (pet == null) {
            throw new BusinessException("宠物不存在！");
        }
        if (pet.getAdoptionStatus() == 1) {
            throw new BusinessException("该宠物已被领养！");
        }
        if (pet.getAdoptionStatus() == 2) {
            throw new BusinessException("该宠物已有其他人申请领养，申请正在审核！");
        }

        //查询：当前用户，针对这只宠物，是否存在  待审核(status=0)  的申请记录
        long count = count(new LambdaQueryWrapper<Adoption>()
                .eq(Adoption::getUserId, adoption.getUserId())
                .eq(Adoption::getPetId, adoption.getPetId())
                .eq(Adoption::getStatus, 0));
        if (count > 0) {
            throw new BusinessException("您已提交过该宠物的领养申请，请等待审核");
        }

        //校验全部通过：设置申请状态为  0待审核 ，保存领养申请记录
        adoption.setStatus(0);
        save(adoption);
        //更新宠物状态为  2审核中
        pet.setAdoptionStatus(2);
        petService.updateById(pet);

    }

    //审核领养申请
    @Override
    public void audit(Long id, Integer status, String auditRemark) {
        Adoption adoption = getById(id);
        if (adoption == null) {
            throw new BusinessException("申请不存在！");
        }
        if (adoption.getStatus() != 0) {
            throw new BusinessException("该申请已审核！");
        }

        adoption.setStatus(status);
        adoption.setAuditRemark(auditRemark);
        adoption.setAuditTime(LocalDateTime.now());
        updateById(adoption);


        Pet pet = petService.getById(adoption.getPetId());
        if (pet != null) {
            //领养状态: 0待领养 1已领养 2审核中
            //状态: 0待审核 1通过 2驳回
            if (status == 1) {
                pet.setAdoptionStatus(1);
            } else if (status == 2) {
                pet.setAdoptionStatus(0);
            }
            petService.updateById(pet);
        }
    }
}
