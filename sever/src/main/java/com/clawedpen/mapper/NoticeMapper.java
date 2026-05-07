package com.clawedpen.mapper;

import com.clawedpen.entity.Notice;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 公告 Mapper 接口
 */
@Mapper
public interface NoticeMapper {
    /** 查询所有公告（按创建时间降序） */
    List<Notice> findAll();
    /** 根据ID查找公告 */
    Notice findById(Integer id);
    /** 插入公告 */
    int insert(Notice notice);
    /** 更新公告 */
    int update(Notice notice);
    /** 删除公告 */
    int deleteById(Integer id);
}