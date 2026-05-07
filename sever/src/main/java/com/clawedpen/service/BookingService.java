package com.clawedpen.service;

import com.clawedpen.dto.BookingDto;
import com.clawedpen.entity.Booking;
import java.util.List;

/**
 * 预约业务接口
 */
public interface BookingService {
    /** 查询所有预约（管理员查看） */
    List<BookingDto> findAll();
    /** 根据用户ID查询预约（普通用户查看自己的预约） */
    List<BookingDto> findByUserId(Integer userId);
    /** 根据ID查找预约 */
    Booking findById(Integer id);
    /** 提交预约 */
    int add(Booking booking);
    /** 审核预约（通过/驳回） */
    int approve(Integer id, Integer status, String adminComment);
    /** 取消预约 */
    int cancel(Integer id);
    /** 统计今日预约数 */
    long countToday();
    /** 统计待审核预约数 */
    long countPending();
    /** 统计已通过预约数 */
    long countApproved();
}