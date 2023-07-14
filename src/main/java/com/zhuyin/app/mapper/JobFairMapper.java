package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.JobFair;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 招聘会表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-24
 */
@Repository
public interface JobFairMapper extends BaseMapper<JobFair> {

    int edit(JobFair jobFair);

    @Select("select * from job_fair limit 10")
    List<JobFair> pageList();
}
