package com.clawedpen.service.impl;

import com.clawedpen.entity.Notice;
import com.clawedpen.mapper.NoticeMapper;
import com.clawedpen.service.NoticeService;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 公告业务实现类
 */
@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeMapper noticeMapper;

    public NoticeServiceImpl(NoticeMapper noticeMapper) {
        this.noticeMapper = noticeMapper;
    }

    @Override
    public List<Notice> findAll() {
        return noticeMapper.findAll();
    }

    @Override
    public Notice findById(Integer id) {
        return noticeMapper.findById(id);
    }

    @Override
    public int add(Notice notice) {
        return noticeMapper.insert(notice);
    }

    @Override
    public int update(Notice notice) {
        return noticeMapper.update(notice);
    }

    @Override
    public int deleteById(Integer id) {
        return noticeMapper.deleteById(id);
    }
}