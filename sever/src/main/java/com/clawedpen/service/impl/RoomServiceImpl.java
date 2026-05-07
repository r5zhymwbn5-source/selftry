package com.clawedpen.service.impl;

import com.clawedpen.entity.MeetingRoom;
import com.clawedpen.mapper.RoomMapper;
import com.clawedpen.service.RoomService;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 会议室业务实现类
 */
@Service
public class RoomServiceImpl implements RoomService {

    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomMapper roomMapper) {
        this.roomMapper = roomMapper;
    }

    @Override
    public List<MeetingRoom> findAll() {
        return roomMapper.findAll();
    }

    @Override
    public MeetingRoom findById(Integer id) {
        return roomMapper.findById(id);
    }

    @Override
    public int add(MeetingRoom room) {
        return roomMapper.insert(room);
    }

    @Override
    public int update(MeetingRoom room) {
        return roomMapper.update(room);
    }

    @Override
    public int deleteById(Integer id) {
        return roomMapper.deleteById(id);
    }

    @Override
    public long countAll() {
        return roomMapper.countAll();
    }
}