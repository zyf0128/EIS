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
 * 
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("resume")
public class Resume implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 个人简历ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 年龄
     */
    private String age;

    /**
     * 身份证号
     */
    private String idNumber;

    /**
     * 民族
     */
    private String nation;

    /**
     * 邮箱
     */
    private String mailbox;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 政治面貌
     */
    private String politicalOutlook;

    /**
     * 专业
     */
    private String major;

    /**
     * 学历
     */
    private String education;

    /**
     * 就业意向
     */
    private String jobIntention;

    /**
     * 预期薪资
     */
    private String expSalary;

    /**
     * 简历文件
     */
    private String resumeFile;

    /**
     * 技能
     */
    private String skill;

    /**
     * 荣誉
     */
    private String honor;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}
