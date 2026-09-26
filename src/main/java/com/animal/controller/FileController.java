package com.animal.controller;

import com.animal.common.Result;
import com.animal.utils.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * 文件上传控制器
 * @author gyy
 *
 * */
@RestController
@RequestMapping("/api/file")
public class FileController {

    @Autowired
    private FileUploadUtil fileUploadUtil;

    /**
     * 上传文件
     * @param file 文件
     * @param subDir 子目录
     * @return 文件访问路径
     */
    @PostMapping("/upload")
    public Result<Map<String, String>> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(defaultValue = "common") String subDir) {
        String url = fileUploadUtil.upload(file, subDir);
        Map<String, String> result = new HashMap<>();
        result.put("url", url);
        return Result.success(result);
    }

}
