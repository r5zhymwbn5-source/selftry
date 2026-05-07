package com.clawedpen.service.impl;

import com.clawedpen.entity.User;
import com.clawedpen.mapper.UserMapper;
import com.clawedpen.service.UserService;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户业务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    // 构造器注入
    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public int register(User user) {
        // 检查用户名是否已存在
        User exist = userMapper.findByUsername(user.getUsername());
        if (exist != null) {
            return -1; // 用户名已存在
        }
        user.setRole(2); // 默认普通用户角色
        return userMapper.insert(user);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public int update(User user) {
        return userMapper.update(user);
    }

    @Override
    public int deleteById(Integer id) {
        return userMapper.deleteById(id);
    }

    @Override
    public int resetPassword(Integer id) {
        User user = new User();
        user.setId(id);
        user.setPassword("123456");
        return userMapper.update(user);
    }

    @Override
    public long countAll() {
        return userMapper.countAll();
    }
}