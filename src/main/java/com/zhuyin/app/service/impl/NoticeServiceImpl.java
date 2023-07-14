package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.Notice;
import com.zhuyin.app.mapper.NoticeMapper;
import com.zhuyin.app.service.NoticeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 公告通知表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<Notice> pageList() {
        List<Notice> notices=  noticeMapper.pageList();
        return notices;
    }

    @Override
    public int edit(Notice notice) {
        return noticeMapper.edit(notice);
    }
}
