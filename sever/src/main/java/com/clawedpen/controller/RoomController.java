package com.clawedpen.controller;

import com.clawedpen.common.Result;
import com.clawedpen.entity.MeetingRoom;
import com.clawedpen.service.RoomService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 会议室控制器
 * 处理会议室的增删改查请求
 */
@RestController
@RequestMapping("/api/room")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    /** 查询所有会议室 */
    @GetMapping("/list")
    public Result<List<MeetingRoom>> list() {
        return Result.ok(roomService.findAll());
    }

    /** 根据ID查询会议室 */
    @GetMapping("/{id}")
    public Result<MeetingRoom> getById(@PathVariable Integer id) {
        MeetingRoom room = roomService.findById(id);
        if (room != null) {
            return Result.ok(room);
        }
        return Result.error("会议室不存在");
    }

    /** 新增会议室 */
    @PostMapping("/add")
    public Result<Void> add(@RequestBody MeetingRoom room) {
        roomService.add(room);
        return Result.ok();
    }

    /** 更新会议室 */
    @PutMapping("/update")
    public Result<Void> update(@RequestBody MeetingRoom room) {
        roomService.update(room);
        return Result.ok();
    }

    /** 删除会议室 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        roomService.deleteById(id);
        return Result.ok();
    }
}