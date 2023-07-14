package com.zhuyin.app.service;

import com.zhuyin.app.entity.Notice;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 公告通知表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface NoticeService extends IService<Notice> {

    List<Notice> pageList();

    int edit(Notice notice);
}
