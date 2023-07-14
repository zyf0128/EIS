package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.JobFair;
import com.zhuyin.app.mapper.JobFairMapper;
import com.zhuyin.app.service.JobFairService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.NullUtil;
import com.zhuyin.app.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.jdbc.Null;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 招聘会表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-24
 */
@Slf4j
@Service
public class JobFairServiceImpl extends ServiceImpl<JobFairMapper, JobFair> implements JobFairService {

    @Autowired
    private JobFairMapper jobFairMapper;

    /**
     *添加招聘会
     * @param jobFair 招聘会信息
     * @return 响应数据
     */
    @Override
    public int add(JobFair jobFair) {

        if(NullUtil.isNull(jobFair)){
            log.info("参数为null!....");
            return -1;
        }
        jobFair.setCreateTime(new Date());
        jobFair.setUpdateTime(new Date());

        int i = jobFairMapper.insert(jobFair);



        if(i <= 0){
            log.info("插入失败！");
            return -1;
        }

        log.info("插入成功！");
        return 1;
    }

    @Override
    public Boolean edit(JobFair jobFair) {
        int i = jobFairMapper.edit(jobFair);
        return i > 0;
    }

    @Override
    public List<JobFair> pageList() {
       List<JobFair> list = jobFairMapper.pageList();
       return list;
    }


}
