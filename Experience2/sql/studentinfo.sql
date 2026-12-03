-- ============================================================================
--  实验一、持久化技术 —— 建库建表脚本
--  数据库：studentinfo
--  说明：脚本可重复执行；重复执行会清空下列表并重建示例数据。
--        表结构与任务书附录一致（t_school 中列名 majorID 沿用任务书原文）。
-- ============================================================================

CREATE DATABASE IF NOT EXISTS `studentinfo`
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE `studentinfo`;

-- ---------------------------------------------------------------------------
-- 1. 学生基础信息表
-- ---------------------------------------------------------------------------
DROP TABLE IF EXISTS `t_student`;
CREATE TABLE `t_student` (
    `id`                int(11)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    `student_id`        varchar(16) DEFAULT NULL COMMENT '学号',
    `name`              varchar(20) DEFAULT NULL COMMENT '学生姓名',
    `sex`               varchar(1)  DEFAULT '1' COMMENT '性别：1-男，0-女，9-未知',
    `major`             varchar(30) DEFAULT NULL COMMENT '专业',
    `school`            varchar(30) DEFAULT NULL COMMENT '所在学院',
    `timeofEnrollment`  date        DEFAULT NULL COMMENT '入学时间',
    `status`            varchar(1)  DEFAULT '1' COMMENT '状态：0-毕业，1-正常，2-休学，3-开除',
    `create_by`         varchar(10) DEFAULT NULL COMMENT '创建者',
    `create_time`       date        DEFAULT NULL COMMENT '创建或修改日期',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '学生基础信息表';

-- ---------------------------------------------------------------------------
-- 2. 专业编码表
-- ---------------------------------------------------------------------------
DROP TABLE IF EXISTS `t_major`;
CREATE TABLE `t_major` (
    `id`          int(11)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    `majorID`     varchar(20) DEFAULT NULL COMMENT '课程编码',
    `name`        varchar(20) DEFAULT NULL COMMENT '课程名称',
    `status`      varchar(1)  DEFAULT '1' COMMENT '状态：1-启用，0-禁用',
    `create_by`   varchar(10) DEFAULT NULL COMMENT '创建者',
    `create_time` date        DEFAULT NULL COMMENT '创建或修改日期',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '专业编码表';

-- ---------------------------------------------------------------------------
-- 3. 学院编码表
--    注意：任务书原文此处列名为 majorID（注释写的是「学院编码」），
--          按实验要求与原文保持一致，未擅自改名。
-- ---------------------------------------------------------------------------
DROP TABLE IF EXISTS `t_school`;
CREATE TABLE `t_school` (
    `id`          int(11)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    `majorID`     varchar(20) DEFAULT NULL COMMENT '学院编码',
    `name`        varchar(20) DEFAULT NULL COMMENT '学院名称',
    `status`      varchar(1)  DEFAULT '1' COMMENT '状态：1-启用，0-禁用',
    `create_by`   varchar(10) DEFAULT NULL COMMENT '创建者',
    `create_time` date        DEFAULT NULL COMMENT '创建或修改日期',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '学院编码表';

-- ---------------------------------------------------------------------------
-- 4. 测试表 t_a（实验指导中的示例表，保留以便对照示例代码）
-- ---------------------------------------------------------------------------
DROP TABLE IF EXISTS `t_a`;
CREATE TABLE `t_a` (
    `id`   int(11)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    `name` varchar(10) DEFAULT NULL COMMENT '姓名',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '测试表';

-- ============================================================================
--  示例数据
-- ============================================================================

-- 学院（学院编码 -> 学院名称）
INSERT INTO `t_school` (`majorID`, `name`, `status`, `create_by`, `create_time`) VALUES
('101', '计算机科学与技术学院', '1', 'admin', '2026-10-15'),
('102', '电子信息学院',         '1', 'admin', '2026-10-15'),
('103', '数学与统计学院',       '1', 'admin', '2026-10-15');

-- 专业（专业编码 -> 专业名称）
INSERT INTO `t_major` (`majorID`, `name`, `status`, `create_by`, `create_time`) VALUES
('1001', '软件工程',         '1', 'admin', '2026-10-15'),
('1002', '计算机科学与技术', '1', 'admin', '2026-10-15'),
('1003', '电子信息工程',     '1', 'admin', '2026-10-15'),
('1004', '信息与计算科学',   '1', 'admin', '2026-10-15');

-- 学生
INSERT INTO `t_student`
(`student_id`, `name`, `sex`, `major`, `school`, `timeofEnrollment`, `status`, `create_by`, `create_time`) VALUES
('20230101', '张华', '1', '1001', '101', '2020-09-01', '1', 'admin', '2026-10-15'),
('20230102', '李娜', '0', '1002', '101', '2020-09-01', '1', 'admin', '2026-10-15'),
('20230201', '王强', '1', '1003', '102', '2021-09-01', '1', 'admin', '2026-10-15'),
('20230202', '张伟', '1', '1004', '103', '2021-09-01', '2', 'admin', '2026-10-15'),
('20240101', '陈静', '0', '1001', '101', '2022-09-01', '1', 'admin', '2026-10-15'),
('20240102', '张三', '1', '1002', '101', '2022-09-01', '0', 'admin', '2026-10-15');

-- t_a 示例数据（注意：name 列为 varchar(10)，示例值不要超过 10 个字符）
INSERT INTO `t_a` (`name`) VALUES ('mybatis'), ('hello');

-- 查看结果
SELECT * FROM `t_student` ORDER BY id;
