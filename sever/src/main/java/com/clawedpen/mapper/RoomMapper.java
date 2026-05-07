package com.clawedpen.mapper;

import com.clawedpen.entity.MeetingRoom;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 会议室 Mapper 接口
 */
@Mapper
public interface RoomMapper {
    /** 查询所有可用会议室 */
    List<MeetingRoom> findAll();
    /** 根据ID查找会议室 */
    MeetingRoom findById(Integer id);
    /** 插入会议室 */
    int insert(MeetingRoom room);
    /** 更新会议室 */
    int update(MeetingRoom room);
    /** 删除会议室 */
    int deleteById(Integer id);
    /** 统计会议室总数 */
    long countAll();
}