package com.clawedpen.service;

import com.clawedpen.entity.User;
import java.util.List;

/**
 * 用户业务接口
 */
public interface UserService {
    /** 用户登录，成功返回用户对象，失败返回 null */
    User login(String username, String password);
    /** 用户注册 */
    int register(User user);
    /** 根据用户名查找用户 */
    User findByUsername(String username);
    /** 根据ID查找用户 */
    User findById(Integer id);
    /** 查询所有用户 */
    List<User> findAll();
    /** 更新用户信息 */
    int update(User user);
    /** 删除用户 */
    int deleteById(Integer id);
    /** 重置用户密码为 123456 */
    int resetPassword(Integer id);
    /** 统计用户总数 */
    long countAll();
}