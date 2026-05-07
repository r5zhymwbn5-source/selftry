package com.clawedpen.common;

import java.util.List;

/**
 * 分页查询结果封装
 * @param <T> 数据类型
 */
public class PageResult<T> {
    /** 总记录数 */
    private long total;
    /** 当前页数据列表 */
    private List<T> rows;

    public PageResult() {}

    public PageResult(long total, List<T> rows) {
        this.total = total;
        this.rows = rows;
    }

    // ==================== Getter/Setter ====================
    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public List<T> getRows() { return rows; }
    public void setRows(List<T> rows) { this.rows = rows; }
}