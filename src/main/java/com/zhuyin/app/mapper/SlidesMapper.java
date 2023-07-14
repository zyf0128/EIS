package com.zhuyin.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhuyin.app.entity.Slides;
import org.springframework.stereotype.Repository;

/**
 * <p>
 * 轮播图 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface SlidesMapper extends BaseMapper<Slides> {


    int edit(Slides slides);
}
