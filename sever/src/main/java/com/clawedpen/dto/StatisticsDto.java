package com.clawedpen.dto;

/**
 * 首页统计数据 DTO
 */
public class StatisticsDto {
    /** 会议室总数 */
    private long roomCount;
    /** 用户总数 */
    private long userCount;
    /** 今日预约数 */
    private long todayBookingCount;
    /** 待审核预约数 */
    private long pendingCount;
    /** 已通过预约数 */
    private long approvedCount;

    // ==================== Getter/Setter ====================
    public long getRoomCount() { return roomCount; }
    public void setRoomCount(long roomCount) { this.roomCount = roomCount; }
    public long getUserCount() { return userCount; }
    public void setUserCount(long userCount) { this.userCount = userCount; }
    public long getTodayBookingCount() { return todayBookingCount; }
    public void setTodayBookingCount(long todayBookingCount) { this.todayBookingCount = todayBookingCount; }
    public long getPendingCount() { return pendingCount; }
    public void setPendingCount(long pendingCount) { this.pendingCount = pendingCount; }
    public long getApprovedCount() { return approvedCount; }
    public void setApprovedCount(long approvedCount) { this.approvedCount = approvedCount; }
}