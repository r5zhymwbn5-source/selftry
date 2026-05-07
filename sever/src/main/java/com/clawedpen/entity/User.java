package com.clawedpen.entity;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * 对应数据库 t_user 表
 */
public class User {
    /** 用户ID */
    private Integer id;
    /** 用户名 */
    private String username;
    /** 密码（明文存储，无需加密） */
    private String password;
    /** 真实姓名 */
    private String realName;
    /** 手机号 */
    private String phone;
    /** 邮箱 */
    private String email;
    /** 角色：1=管理员，2=普通用户 */
    private Integer role;
    /** 创建时间 */
    private LocalDateTime createTime;

    // ==================== Getter/Setter ====================
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getRole() { return role; }
    public void setRole(Integer role) { this.role = role; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}