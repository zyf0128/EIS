package com.zhuyin.app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 个人简历
 * </p>
 *
 * @author zhuyin
 * @since 2023-04-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("curriculum_vitae")
public class CurriculumVitae implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 个人简历ID
     */
      @TableId(value = "curriculum_vitae_id", type = IdType.AUTO)
    private Integer curriculumVitaeId;

    /**
     * 姓名
     */
    private String fullName;

    /**
     * 性别
     */
    private String gender;

    /**
     * 年龄
     */
    private String age;

    /**
     * 身份证
     */
    private String id;

    /**
     * 民族
     */
    private String nation;

    /**
     * 邮箱
     */
    private String mailbox;

    /**
     * 联系电话
     */
    private String contactNumber;

    /**
     * 政治面貌
     */
    private String politicalOutlook;

    /**
     * 专业
     */
    private String major;

    /**
     * 最高学历
     */
    private String highestEducation;

    /**
     * 求职意向
     */
    private String jobIntention;

    /**
     * 预期薪资
     */
    private String expectedSalary;

    /**
     * 简历文件
     */
    private String resumeFile;

    /**
     * 头像
     */
    private String headPortrait;

    /**
     *  毕业生id
     */
    private String  userId;

    /**
     * 工作经验
     */
    private String handsOnBackground;

    /**
     * 技能特长
     */
    private String skillSpecialty;

    /**
     * 荣誉证书
     */
    private String certificateOfHonor;

    /**
     * 自我评价
     */
    private String selfEvaluation;

    /**
     * 点击数
     */
    private Integer hits;

    /**
     * 智能推荐
     */
    private Integer recommend;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}
