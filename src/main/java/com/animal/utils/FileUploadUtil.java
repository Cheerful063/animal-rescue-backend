package com.animal.utils;

import cn.hutool.core.util.IdUtil;
import com.animal.common.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * 文件上传工具类
 * @author gyy
 * */
@Component
public class FileUploadUtil {

    @Value("${file.upload-path}")
    private String uploadPath;

    /**
     * 上传文件到指定目录
     * @param file 上传的文件
     * @param subDir 子目录 -> pet、banner等目录
     * @return 文件访问路径
     * */

    public String upload(MultipartFile file, String subDir) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("上传文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        String suffix = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        String fileName = IdUtil.simpleUUID() + suffix;
        String dirPath = uploadPath + subDir + "/";
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File destFile = new File(dirPath + fileName);
        try {
            file.transferTo(destFile);
        } catch (IOException e) {
            throw new BusinessException("文件上传失败：" + e.getMessage());
        }

        return "/uploads/" + subDir + "/" + fileName;
    }

    /**
     * 删除文件
     *
     * @param filePath 文件路径
     */
    public void delete(String filePath) {
        if (filePath != null && filePath.startsWith("/uploads/")) {
            String realPath = uploadPath + filePath.replace("/uploads/", "");
            cn.hutool.core.io.FileUtil.del(realPath);
        }
    }
}
