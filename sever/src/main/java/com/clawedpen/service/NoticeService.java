package com.clawedpen.service;

import com.clawedpen.entity.Notice;
import java.util.List;

/**
 * 公告业务接口
 */
public interface NoticeService {
    /** 查询所有公告 */
    List<Notice> findAll();
    /** 根据ID查找公告 */
    Notice findById(Integer id);
    /** 新增公告 */
    int add(Notice notice);
    /** 更新公告 */
    int update(Notice notice);
    /** 删除公告 */
    int deleteById(Integer id);
}