package com.zhuyin.app.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhuyin.app.group.InsertGroup;
import com.zhuyin.app.group.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Null;
import java.io.Serializable;

/**
 * <p>
 * 图片 实体类
 * 用于保存 图片信息；
 * </p>
 *
 * @author zhuyin
 * @since 2023-04-13
 */
@Data
public class Image implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;

    /**
     * 跳转路径
     */
    private String href;

    /**
     * 图片路径
     */
    private String url;

    /**
     * 兜底数据
     */
    private String alt;
}
