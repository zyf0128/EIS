package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.Notice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 公告通知表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface NoticeMapper extends BaseMapper<Notice> {

    @Select("select * from notice limit 10")
    List<Notice> pageList();

    int edit(Notice notice);
}
