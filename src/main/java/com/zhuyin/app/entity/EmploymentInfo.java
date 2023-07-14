package com.zhuyin.app.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 就业信息
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("employment_info")
public class EmploymentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 毕业生ID,关联毕业生表
     */
    private String userId;

    /**
     * 就业编号
     */
    private String number;

    /**
     * 就业方向: 考研,考编,就业,创业
     */
    private String employmentDirection;

    /**
     * 就业公司
     */
    private String employmentCompany;

    /**
     * 就业岗位
     */
    private String jobs;

    /**
     * 就业时间
     */
    private Date employmentTime;

    /**
     * 就业薪资
     */
    private Integer employmentSalary;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /*
    冗余字段， 用来接收 级联查询 的数据
     */

    @TableField(exist = false)
    private Graduate graduate;



}
