package com.zhuyin.app.service;

import com.zhuyin.app.entity.JobFair;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 招聘会表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-24
 */
public interface JobFairService extends IService<JobFair> {

    int add(JobFair jobFair);

    Boolean edit(JobFair jobFair);

    List<JobFair> pageList();
}
