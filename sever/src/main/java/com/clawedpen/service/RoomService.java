package com.clawedpen.service;

import com.clawedpen.entity.MeetingRoom;
import java.util.List;

/**
 * 会议室业务接口
 */
public interface RoomService {
    /** 查询所有会议室 */
    List<MeetingRoom> findAll();
    /** 根据ID查找会议室 */
    MeetingRoom findById(Integer id);
    /** 新增会议室 */
    int add(MeetingRoom room);
    /** 更新会议室 */
    int update(MeetingRoom room);
    /** 删除会议室 */
    int deleteById(Integer id);
    /** 统计会议室总数 */
    long countAll();
}