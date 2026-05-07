package com.clawedpen.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web 配置
 * 配置文件上传的虚拟路径映射，使前端能访问 D:/uploads 目录下的图片
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /** 文件上传路径（从 application.yml 读取） */
    @Value("${upload.path}")
    private String uploadPath;

    /**
     * 配置静态资源映射
     * 访问 /uploads/** 时映射到 D:/uploads/ 目录
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath);
    }
}