package com.clawedpen.entity;

import java.time.LocalDateTime;

/**
 * 会议室实体类
 * 对应数据库 t_meeting_room 表
 */
public class MeetingRoom {
    /** 会议室ID */
    private Integer id;
    /** 会议室名称 */
    private String name;
    /** 所在位置 */
    private String location;
    /** 容纳人数 */
    private Integer capacity;
    /** 配备设备 */
    private String equipment;
    /** 描述信息 */
    private String description;
    /** 图片路径 */
    private String image;
    /** 状态：1=可用，0=不可用 */
    private Integer status;
    /** 创建时间 */
    private LocalDateTime createTime;

    // ==================== Getter/Setter ====================
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public String getEquipment() { return equipment; }
    public void setEquipment(String equipment) { this.equipment = equipment; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}