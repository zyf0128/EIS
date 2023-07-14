package com.zhuyin.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhuyin.app.entity.Slides;

/**
 * <p>
 * 轮播图 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface SlidesService extends IService<Slides> {

    Integer add(String url);

    int edit(Slides slides);
}
