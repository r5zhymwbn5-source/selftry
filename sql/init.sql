-- =============================================
-- java1234会议室预约管理系统 - 数据库初始化脚本
-- 数据库：MySQL 8.0
-- 端口：3306
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `java1234_meeting` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `java1234_meeting`;

-- =============================================
-- 1. 用户表
-- =============================================
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码（明文存储）',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `role` TINYINT NOT NULL DEFAULT 2 COMMENT '角色：1=管理员，2=普通用户',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- =============================================
-- 2. 会议室表
-- =============================================
DROP TABLE IF EXISTS `t_meeting_room`;
CREATE TABLE `t_meeting_room` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '会议室ID',
    `name` VARCHAR(100) NOT NULL COMMENT '会议室名称',
    `location` VARCHAR(200) DEFAULT NULL COMMENT '所在位置',
    `capacity` INT NOT NULL DEFAULT 10 COMMENT '容纳人数',
    `equipment` VARCHAR(500) DEFAULT NULL COMMENT '配备设备（投影仪、白板等）',
    `description` VARCHAR(1000) DEFAULT NULL COMMENT '描述信息',
    `image` VARCHAR(500) DEFAULT NULL COMMENT '图片路径',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=可用，0=不可用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会议室表';

-- =============================================
-- 3. 预约表
-- =============================================
DROP TABLE IF EXISTS `t_booking`;
CREATE TABLE `t_booking` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '预约ID',
    `room_id` INT NOT NULL COMMENT '会议室ID',
    `user_id` INT NOT NULL COMMENT '预约人ID',
    `title` VARCHAR(200) NOT NULL COMMENT '会议标题',
    `start_time` DATETIME NOT NULL COMMENT '开始时间',
    `end_time` DATETIME NOT NULL COMMENT '结束时间',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=待审核，2=已通过，3=已驳回，4=已取消',
    `admin_comment` VARCHAR(500) DEFAULT NULL COMMENT '管理员审核意见',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_room_id` (`room_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- =============================================
-- 4. 公告表
-- =============================================
DROP TABLE IF EXISTS `t_notice`;
CREATE TABLE `t_notice` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
    `title` VARCHAR(200) NOT NULL COMMENT '公告标题',
    `content` TEXT COMMENT '公告内容',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- =============================================
-- 测试数据
-- =============================================

-- 插入管理员账号（密码均为 123456）
INSERT INTO `t_user` (`username`, `password`, `real_name`, `phone`, `email`, `role`) VALUES
('admin', '123456', '系统管理员', '13800000001', 'admin@java1234.com', 1),
('zhangsan', '123456', '张三', '13800000002', 'zhangsan@java1234.com', 2),
('lisi', '123456', '李四', '13800000003', 'lisi@java1234.com', 2),
('wangwu', '123456', '王五', '13800000004', 'wangwu@java1234.com', 2),
('zhaoliu', '123456', '赵六', '13800000005', 'zhaoliu@java1234.com', 2);

-- 插入会议室测试数据
INSERT INTO `t_meeting_room` (`name`, `location`, `capacity`, `equipment`, `description`, `status`) VALUES
('创新会议室', '行政楼A栋301室', 10, '投影仪、白板、视频会议系统', '适合小型团队会议和头脑风暴，环境舒适安静', 1),
('科技会议室', '行政楼A栋302室', 20, '投影仪、白板、音响系统', '中型会议室，配备现代化办公设备，适合部门例会', 1),
('未来会议室', '行政楼B栋101室', 30, '投影仪、白板、音响系统、同声传译', '大型多功能会议室，可承接重要接待和大型培训', 1),
('星辰会议室', '行政楼B栋102室', 6, '白板、电视屏幕', '小型洽谈室，适合快速沟通和小范围讨论', 1),
('智慧会议室', '行政楼C栋201室', 50, '投影仪、白板、音响系统、同声传译、舞台灯光', '超大型报告厅，可举办大型会议、讲座和年会', 1),
('阳光会议室', '行政楼C栋202室', 15, '投影仪、白板', '朝南明亮会议室，适合日常会议使用', 0);

-- 插入预约测试数据（张三和李四各有几条预约记录）
INSERT INTO `t_booking` (`room_id`, `user_id`, `title`, `start_time`, `end_time`, `status`, `admin_comment`) VALUES
(1, 2, '产品需求评审会', '2026-05-08 09:00:00', '2026-05-08 11:00:00', 2, '已批准，请准时使用'),
(2, 2, '技术方案讨论', '2026-05-08 14:00:00', '2026-05-08 16:00:00', 1, NULL),
(3, 3, '部门季度总结', '2026-05-09 10:00:00', '2026-05-09 12:00:00', 2, '同意'),
(1, 3, '新员工培训', '2026-05-10 08:00:00', '2026-05-10 12:00:00', 3, '该时段会议室维护中，请改约其他时间'),
(4, 4, '客户洽谈', '2026-05-11 15:00:00', '2026-05-11 16:30:00', 1, NULL),
(2, 5, '项目进度同步', '2026-05-12 09:00:00', '2026-05-12 10:00:00', 4, NULL);

-- 插入公告测试数据
INSERT INTO `t_notice` (`title`, `content`) VALUES
('系统上线通知', 'java1234会议室预约管理系统已于2026年5月正式上线运行，欢迎各位同事使用！如有任何问题，请联系管理员。'),
('会议室使用规范', '请各位同事在使用会议室后保持卫生整洁，关闭投影仪等设备，离开时确认门窗锁好。共同维护良好的办公环境。'),
('系统维护通知', '系统将于本周六凌晨2:00-4:00进行维护升级，届时系统将暂停服务。请大家提前做好安排，给您带来不便敬请谅解。');