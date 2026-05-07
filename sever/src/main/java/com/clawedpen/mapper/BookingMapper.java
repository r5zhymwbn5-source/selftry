package com.clawedpen.mapper;

import com.clawedpen.dto.BookingDto;
import com.clawedpen.entity.Booking;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约 Mapper 接口
 */
@Mapper
public interface BookingMapper {
    /** 查询所有预约（含会议室名和用户名） */
    List<BookingDto> findAll();
    /** 根据用户ID查询预约 */
    List<BookingDto> findByUserId(Integer userId);
    /** 根据ID查找预约 */
    Booking findById(Integer id);
    /** 插入预约 */
    int insert(Booking booking);
    /** 更新预约状态（审核） */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status,
                     @Param("adminComment") String adminComment);
    /** 取消预约 */
    int cancelById(Integer id);
    /** 检查时间段内该会议室是否已有通过的预约 */
    int checkConflict(@Param("roomId") Integer roomId, @Param("startTime") LocalDateTime startTime,
                      @Param("endTime") LocalDateTime endTime);
    /** 统计今日预约总数 */
    long countToday();
    /** 统计待审核预约数 */
    long countPending();
    /** 统计已通过预约数 */
    long countApproved();
}