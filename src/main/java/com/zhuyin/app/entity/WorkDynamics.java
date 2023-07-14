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
 * 工作动态表
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("work_dynamics")
public class WorkDynamics implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */

      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容：
     */
    private String content;

    /**
     * 作者ID, 用来关联 用户（admin）表
     */
    private String author;

    /**
     * 文章创建的时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createdTime;

    /**
     * 文章更新的时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 文章状态： 未发布| 已发布| 已删除
     */

    private String state;


}
