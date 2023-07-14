package com.zhuyin.app.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 毕业生用户表
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("graduate")
public class Graduate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 用户性别，女0，男1，保密2
     */
    private String gender;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 专业
     */
    private String profession;

    /**
     * 班级
     */
    private String empClass;

    /**
     * 年级: 例如: 2023届
     */
    private String grade;

    /*
    冗余字段
    用来接收 用户的信息
    要加上  @TableField(exist = false)  标识数据库中没有这个字段，mybatis plus 在执行的时候应该忽略这个字段
     */
    @TableField(exist = false)
    private User user;

    /**
     *
     * @param realName
     * @param gender
     * @param phone
     * @param email
     * @param profession
     * @param empClass
     * @param grade
     */
    public Graduate(String realName, String gender, String phone, String email, String profession, String empClass, String grade,User user) {
        this.realName = realName;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.profession = profession;
        this.empClass = empClass;
        this.grade = grade;
        this.user = user;
    }

    public Graduate() {
    }
}
