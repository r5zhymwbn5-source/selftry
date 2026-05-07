package com.clawedpen.controller;

import com.clawedpen.common.Result;
import com.clawedpen.dto.LoginDto;
import com.clawedpen.entity.User;
import com.clawedpen.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 用户控制器
 * 处理登录、注册、用户管理相关请求
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户登录
     * 明文密码比对，成功返回用户信息
     */
    @PostMapping("/login")
    public Result<User> login(@RequestBody LoginDto loginDto) {
        User user = userService.login(loginDto.getUsername(), loginDto.getPassword());
        if (user != null) {
            return Result.ok(user);
        }
        return Result.error("用户名或密码错误");
    }

    /**
     * 用户注册
     * 默认注册为普通用户（role=2），密码明文存储
     */
    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        int result = userService.register(user);
        if (result == -1) {
            return Result.error("用户名已存在");
        }
        if (result > 0) {
            return Result.ok();
        }
        return Result.error("注册失败");
    }

    /** 查询所有用户（管理员） */
    @GetMapping("/list")
    public Result<List<User>> list() {
        return Result.ok(userService.findAll());
    }

    /** 根据ID查询用户 */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user != null) {
            return Result.ok(user);
        }
        return Result.error("用户不存在");
    }

    /** 更新用户信息（管理员） */
    @PutMapping("/update")
    public Result<Void> update(@RequestBody User user) {
        userService.update(user);
        return Result.ok();
    }

    /** 删除用户（管理员） */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        userService.deleteById(id);
        return Result.ok();
    }

    /** 重置用户密码为 123456（管理员） */
    @PutMapping("/resetPassword/{id}")
    public Result<Void> resetPassword(@PathVariable Integer id) {
        userService.resetPassword(id);
        return Result.ok();
    }
}