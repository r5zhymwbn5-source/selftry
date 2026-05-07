package com.clawedpen.controller;

import com.clawedpen.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 文件上传控制器
 * 处理会议室图片等文件的上传
 */
@RestController
@RequestMapping("/api/file")
public class FileController {

    /** 文件上传路径（从 application.yml 读取） */
    @Value("${upload.path}")
    private String uploadPath;

    /**
     * 上传文件
     * 文件保存到 D:/uploads/ 目录，返回可访问的 URL 路径
     */
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }

        // 生成唯一文件名（保留原扩展名）
        String originalName = file.getOriginalFilename();
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf("."));
        }
        String newFileName = UUID.randomUUID().toString() + ext;

        // 确保上传目录存在
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 保存文件
        try {
            File dest = new File(dir, newFileName);
            file.transferTo(dest);
            // 返回文件访问路径
            String url = "/uploads/" + newFileName;
            return Result.ok(url);
        } catch (IOException e) {
            return Result.error("文件上传失败：" + e.getMessage());
        }
    }
}