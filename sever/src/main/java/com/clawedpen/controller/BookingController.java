package com.clawedpen.controller;

import com.clawedpen.common.Result;
import com.clawedpen.dto.BookingDto;
import com.clawedpen.entity.Booking;
import com.clawedpen.service.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 预约控制器
 * 处理会议室预约、审核、取消等请求
 */
@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /** 查询所有预约（管理员查看） */
    @GetMapping("/list")
    public Result<List<BookingDto>> list() {
        return Result.ok(bookingService.findAll());
    }

    /** 根据用户ID查询预约（普通用户查看自己的预约） */
    @GetMapping("/myList")
    public Result<List<BookingDto>> myList(@RequestParam Integer userId) {
        return Result.ok(bookingService.findByUserId(userId));
    }

    /** 根据ID查询预约 */
    @GetMapping("/{id}")
    public Result<Booking> getById(@PathVariable Integer id) {
        Booking booking = bookingService.findById(id);
        if (booking != null) {
            return Result.ok(booking);
        }
        return Result.error("预约不存在");
    }

    /** 提交预约 */
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Booking booking) {
        int result = bookingService.add(booking);
        if (result == -1) {
            return Result.error("该时间段已被预约，请选择其他时间");
        }
        if (result > 0) {
            return Result.ok();
        }
        return Result.error("预约失败");
    }

    /** 审核预约（通过/驳回） */
    @PutMapping("/approve/{id}")
    public Result<Void> approve(@PathVariable Integer id,
                                @RequestParam Integer status,
                                @RequestParam(required = false) String adminComment) {
        bookingService.approve(id, status, adminComment);
        return Result.ok();
    }

    /** 取消预约 */
    @PutMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable Integer id) {
        bookingService.cancel(id);
        return Result.ok();
    }
}