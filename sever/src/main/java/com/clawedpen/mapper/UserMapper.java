package com.clawedpen.mapper;

import com.clawedpen.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 用户 Mapper 接口
 */
@Mapper
public interface UserMapper {
    /** 根据用户名查找用户 */
    User findByUsername(String username);
    /** 根据ID查找用户 */
    User findById(Integer id);
    /** 查询所有用户 */
    List<User> findAll();
    /** 插入用户 */
    int insert(User user);
    /** 更新用户信息 */
    int update(User user);
    /** 删除用户 */
    int deleteById(Integer id);
    /** 统计用户总数 */
    long countAll();
}