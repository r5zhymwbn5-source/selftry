package com.clawedpen.dto;

import com.clawedpen.entity.Booking;

/**
 * 预约 DTO，扩展 Booking 实体，附带会议室名称和预约人姓名
 */
public class BookingDto extends Booking {
    /** 会议室名称 */
    private String roomName;
    /** 预约人姓名 */
    private String userName;

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}