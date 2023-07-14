/*
 Navicat Premium Data Transfer

 Source Server         : root
 Source Server Type    : MySQL
 Source Server Version : 80022
 Source Host           : localhost:3306
 Source Schema         : eis

 Target Server Type    : MySQL
 Target Server Version : 80022
 File Encoding         : 65001

 Date: 04/05/2023 19:11:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`
(
    `id`      int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户ID',
    `phone`   varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '手机号码',
    `email`   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 7
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for company
-- ----------------------------
DROP TABLE IF EXISTS `company`;
CREATE TABLE `company`
(
    `id`           int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户ID',
    `name`         varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '联系人姓名',
    `gender`       varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '联系人性别',
    `phone`        varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '手机号码',
    `email`        varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
    `address`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司地址',
    `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司名称',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 9
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '企业用户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for curriculum_vitae
-- ----------------------------
DROP TABLE IF EXISTS `curriculum_vitae`;
CREATE TABLE `curriculum_vitae`
(
    `curriculum_vitae_id`  int(0)                                                  NOT NULL AUTO_INCREMENT COMMENT '个人简历ID',
    `full_name`            varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '姓名',
    `gender`               varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '性别',
    `age`                  varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '年龄',
    `id`                   varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '身份证',
    `nation`               varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '民族',
    `mailbox`              varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '邮箱',
    `contact_number`       varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '联系电话',
    `political_outlook`    varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '政治面貌',
    `major`                varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '专业',
    `highest_education`    varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '最高学历',
    `job_intention`        varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '求职意向',
    `expected_salary`      varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '预期薪资',
    `resume_file`          varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '简历文件',
    `head_portrait`        varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '头像',
    `user_id`              varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT '0' COMMENT '用户ID',
    `hands_on_background`  text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '工作经验',
    `skill_specialty`      text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '技能特长',
    `certificate_of_honor` text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '荣誉证书',
    `self_evaluation`      text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '自我评价',
    `hits`                 int(0)                                                  NULL     DEFAULT 0 COMMENT '点击数',
    `recommend`            int(0)                                                  NULL     DEFAULT 0 COMMENT '智能推荐',
    `create_time`          datetime(0)                                             NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
    `update_time`          timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
    PRIMARY KEY (`curriculum_vitae_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 15
  CHARACTER SET = utf8
  COLLATE = utf8_general_ci COMMENT = '个人简历'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for employment_info
-- ----------------------------
DROP TABLE IF EXISTS `employment_info`;
CREATE TABLE `employment_info`
(
    `id`                   int(0)                                                  NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`              varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '毕业生ID,关联毕业生表',
    `number`               varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '就业编号',
    `employment_direction` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '就业方向: 考研,考编,就业,创业',
    `employment_company`   varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT '' COMMENT '就业公司',
    `jobs`                 varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT '' COMMENT '就业岗位',
    `employment_time`      date                                                    NULL     DEFAULT NULL COMMENT '就业时间',
    `employment_salary`    int(0)                                                  NULL     DEFAULT 0 COMMENT '就业薪资',
    `create_time`          datetime(0)                                             NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
    `update_time`          timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 15
  CHARACTER SET = utf8
  COLLATE = utf8_general_ci COMMENT = '就业信息'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for graduate
-- ----------------------------
DROP TABLE IF EXISTS `graduate`;
CREATE TABLE `graduate`
(
    `id`         int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户ID',
    `real_name`  varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '真实姓名',
    `gender`     varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '用户性别，女0，男1，保密2',
    `phone`      varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT NULL COMMENT '手机号码',
    `email`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
    `profession` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '专业',
    `emp_class`  varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '班级',
    `grade`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '年级: 例如: 2023届',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 8
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '毕业生用户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for job_fair
-- ----------------------------
DROP TABLE IF EXISTS `job_fair`;
CREATE TABLE `job_fair`
(
    `id`          int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `company`     varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司名称',
    `school`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '举办学校',
    `held_date`   date                                                          NULL DEFAULT NULL COMMENT '举办日期',
    `title`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '招聘会标题',
    `place`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '招聘会地点',
    `time`        datetime(0)                                                   NULL DEFAULT NULL COMMENT '招聘会时间',
    `hits`        int(0)                                                        NULL DEFAULT NULL COMMENT '浏览次数',
    `detail`      longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci     NULL COMMENT '招聘会详情',
    `create_time` date                                                          NULL DEFAULT NULL COMMENT '创建时间',
    `update_time` date                                                          NULL DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 5
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '招聘会表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`
(
    `id`          mediumint(0) UNSIGNED                                   NOT NULL AUTO_INCREMENT COMMENT '公告主键：',
    `title`       varchar(125) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '' COMMENT '标题：',
    `author`      varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '作者',
    `content`     longtext CHARACTER SET utf8 COLLATE utf8_general_ci     NULL COMMENT '正文：',
    `create_time` timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间：',
    `update_time` timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间：',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = MyISAM
  AUTO_INCREMENT = 11
  CHARACTER SET = utf8
  COLLATE = utf8_general_ci COMMENT = '公告：'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for slides
-- ----------------------------
DROP TABLE IF EXISTS `slides`;
CREATE TABLE `slides`
(
    `id`          int(0) UNSIGNED                                         NOT NULL AUTO_INCREMENT COMMENT '轮播图ID：',
    `title`       varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '标题：',
    `content`     longtext CHARACTER SET utf8 COLLATE utf8_general_ci     NULL COMMENT '内容：',
    `url`         varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '链接：',
    `href`        varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '跳转路径',
    `author`      varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '作者',
    `hits`        int(0) UNSIGNED                                         NOT NULL DEFAULT 0 COMMENT '点击量：',
    `create_time` timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间：',
    `update_time` timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间：',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = MyISAM
  AUTO_INCREMENT = 21
  CHARACTER SET = utf8
  COLLATE = utf8_general_ci COMMENT = '轮播图：'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`
(
    `id`          int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`     varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户ID',
    `type`        varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL DEFAULT '管理员' COMMENT '用户类型',
    `avatar`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL     DEFAULT NULL COMMENT '头像',
    `username`    varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '登录帐号',
    `password`    varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '登录密码',
    `state`       int(0)                                                        NOT NULL COMMENT '登录状态',
    `create_time` datetime(0)                                                   NOT NULL COMMENT '创建日期',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `user_id` (`user_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 29
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for work_dynamics
-- ----------------------------
DROP TABLE IF EXISTS `work_dynamics`;
CREATE TABLE `work_dynamics`
(
    `id`           int(0)                                                        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`        varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
    `content`      longtext CHARACTER SET utf8 COLLATE utf8_general_ci           NULL COMMENT '内容：',
    `author`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者ID, 用来关联 用户（admin）表',
    `created_time` datetime(0)                                                   NULL DEFAULT NULL COMMENT '文章创建的时间',
    `update_time`  datetime(0)                                                   NULL DEFAULT NULL COMMENT '文章更新的时间',
    `state`        varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NULL DEFAULT '未发布' COMMENT '文章状态： 未发布| 已发布| 已删除',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 12
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '工作动态表'
  ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;


DROP TABLE IF EXISTS `curriculum_vitae`;
CREATE TABLE `curriculum_vitae`
(
    `curriculum_vitae_id`  int(0)                                                  NOT NULL AUTO_INCREMENT COMMENT '个人简历ID',
    `full_name`            varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '姓名',
    `gender`               varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '性别',
    `age`                  varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '年龄',
    `id`                   varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '身份证',
    `nation`               varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '民族',
    `mailbox`              varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '邮箱',
    `contact_number`       varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '联系电话',
    `political_outlook`    varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '政治面貌',
    `major`                varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '专业',
    `highest_education`    varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '最高学历',
    `job_intention`        varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '求职意向',
    `expected_salary`      varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci  NULL     DEFAULT NULL COMMENT '预期薪资',
    `resume_file`          varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '简历文件',
    `head_portrait`        varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT NULL COMMENT '头像',
    `user_id`              varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL     DEFAULT '0' COMMENT '用户ID',
    `hands_on_background`  text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '工作经验',
    `skill_specialty`      text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '技能特长',
    `certificate_of_honor` text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '荣誉证书',
    `self_evaluation`      text CHARACTER SET utf8 COLLATE utf8_general_ci         NULL COMMENT '自我评价',
    `hits`                 int(0)                                                  NULL     DEFAULT 0 COMMENT '点击数',
    `recommend`            int(0)                                                  NULL     DEFAULT 0 COMMENT '智能推荐',
    `create_time`          datetime(0)                                             NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
    `update_time`          timestamp(0)                                            NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
    PRIMARY KEY (`curriculum_vitae_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 15
  CHARACTER SET = utf8
  COLLATE = utf8_general_ci COMMENT = '个人简历'
  ROW_FORMAT = Dynamic;


use eis;

DROP TABLE IF EXISTS resume;
create table resume
(
    id                int          NOT NULL AUTO_INCREMENT COMMENT '个人简历ID',
    user_id           varchar(255) not null comment '用户ID',
    name              varchar(64) comment '姓名',
    gender            varchar(2) comment '性别',
    age               varchar(64) comment '年龄',
    id_number         varchar(64) comment '身份证号',
    nation            varchar(64) comment '民族',
    mailbox           varchar(128) comment '邮箱',
    phone             varchar(11) comment '手机号',
    political_outlook varchar(64) comment '政治面貌',
    major             varchar(128) comment '专业',
    education         varchar(128) comment '学历',
    job_intention     varchar(128) comment '就业意向',
    exp_salary        varchar(64) comment '预期薪资',
    resume_file       varchar(255) comment '简历文件',
    skill             longtext comment '技能',
    honor             longtext comment '荣誉',
    create_time       datetime comment '创建时间',
    update_time       timestamp comment '更新时间',
    PRIMARY KEY (`id`) USING BTREE
);

select id, user_id, name, gender, age, id_number, nation, mailbox, phone, political_outlook, major, education, job_intention, exp_salary, resume_file, skill, honor, create_time, update_time from resume;