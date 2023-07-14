package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.Slides;
import com.zhuyin.app.mapper.SlidesMapper;
import com.zhuyin.app.service.SlidesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.NullUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 轮播图 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Service
public class SlidesServiceImpl extends ServiceImpl<SlidesMapper, Slides> implements SlidesService {

    @Autowired
    private SlidesMapper slidesMapper;

    @Override
    public Integer add(String  url) {

        Slides slides = new Slides();
        slides.setUrl(url);
        slides.setHref("page/working/workingDetail.html");

        return slidesMapper.insert(slides);
    }

    @Override
    public int edit(Slides slides) {

        int edit = slidesMapper.edit(slides);

        return edit;
    }
}
