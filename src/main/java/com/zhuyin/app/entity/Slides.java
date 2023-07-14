package com.zhuyin.app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 轮播图：
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("slides")
public class Slides implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 轮播图ID：
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 标题：
     */
    private String title;

    /**
     * 内容：
     */
    private String content;

    /**
     * 链接：
     */
    private String url;

    /**
     * 跳转路径
     */
    private String href;

    /**
     * 作者
     */
    private String author;

    /**
     * 点击量：
     */
    private Integer hits;

    /**
     * 创建时间：
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone="GMT+8")
    private Date createTime;

    /**
     * 更新时间：
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone="GMT+8")
    private Date updateTime;


}
