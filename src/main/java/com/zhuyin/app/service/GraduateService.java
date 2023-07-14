package com.zhuyin.app.service;

import com.zhuyin.app.entity.Graduate;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 毕业生用户表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface GraduateService extends IService<Graduate> {

    Integer graduateAdd(Graduate graduate);

    List<Graduate> graduateList();

    Integer delete(String userId);

    Integer updateByUserId(Graduate graduate);
}
