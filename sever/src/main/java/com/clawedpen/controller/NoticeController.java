package com.clawedpen.controller;

import com.clawedpen.common.Result;
import com.clawedpen.entity.Notice;
import com.clawedpen.service.NoticeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 公告控制器
 * 处理系统公告的增删改查请求
 */
@RestController
@RequestMapping("/api/notice")
public class NoticeController {

    private final NoticeService noticeService;

    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    /** 查询所有公告 */
    @GetMapping("/list")
    public Result<List<Notice>> list() {
        return Result.ok(noticeService.findAll());
    }

    /** 根据ID查询公告 */
    @GetMapping("/{id}")
    public Result<Notice> getById(@PathVariable Integer id) {
        Notice notice = noticeService.findById(id);
        if (notice != null) {
            return Result.ok(notice);
        }
        return Result.error("公告不存在");
    }

    /** 新增公告 */
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Notice notice) {
        noticeService.add(notice);
        return Result.ok();
    }

    /** 更新公告 */
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Notice notice) {
        noticeService.update(notice);
        return Result.ok();
    }

    /** 删除公告 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        noticeService.deleteById(id);
        return Result.ok();
    }
}