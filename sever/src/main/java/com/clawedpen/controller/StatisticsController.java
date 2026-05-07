package com.clawedpen.controller;

import com.clawedpen.common.Result;
import com.clawedpen.dto.StatisticsDto;
import com.clawedpen.service.BookingService;
import com.clawedpen.service.RoomService;
import com.clawedpen.service.UserService;
import org.springframework.web.bind.annotation.*;

/**
 * 统计控制器
 * 为首页数据大屏提供统计数据
 */
@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final RoomService roomService;
    private final UserService userService;
    private final BookingService bookingService;

    public StatisticsController(RoomService roomService, UserService userService, BookingService bookingService) {
        this.roomService = roomService;
        this.userService = userService;
        this.bookingService = bookingService;
    }

    /** 获取首页统计数据 */
    @GetMapping("/home")
    public Result<StatisticsDto> home() {
        StatisticsDto dto = new StatisticsDto();
        dto.setRoomCount(roomService.countAll());
        dto.setUserCount(userService.countAll());
        dto.setTodayBookingCount(bookingService.countToday());
        dto.setPendingCount(bookingService.countPending());
        dto.setApprovedCount(bookingService.countApproved());
        return Result.ok(dto);
    }
}