package com.zhuyin.app.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhuyin.app.entity.Notice;
import com.zhuyin.app.entity.WorkDynamics;
import com.zhuyin.app.mapper.WorkDynamicsMapper;
import com.zhuyin.app.service.WorkDynamicsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工作动态表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-19
 */
@Slf4j
@Service
public class WorkDynamicsServiceImpl extends ServiceImpl<WorkDynamicsMapper, WorkDynamics> implements WorkDynamicsService {


    @Autowired
    private WorkDynamicsMapper workDynamicsMapper;
    @Override
    public Page<WorkDynamics> paging(long current, long size) {
        // 构建MP的分页实例
        Page<WorkDynamics> page = new Page<>(current, size);
        Page<WorkDynamics> workDynamicsPage = workDynamicsMapper.selectPage(page, null);

        // 获取分页信息
        log.info("当前第几页: {}", workDynamicsPage.getCurrent());
        log.info("每页多少条: {}", workDynamicsPage.getSize());
        log.info("一共多少页: {}", workDynamicsPage.getPages());
        log.info("一共多少条: {}", workDynamicsPage.getTotal());
        log.info("是否有上一页: {}", workDynamicsPage.hasPrevious());
        log.info("是否有下一页: {}", workDynamicsPage.hasNext());
        log.info("数据: {}", workDynamicsPage.getRecords());
        return workDynamicsPage;
    }

    @Override
    public int edit(WorkDynamics workDynamics) {

        workDynamics.setUpdateTime(new Date());
        workDynamics.setState("已发布");

        return workDynamicsMapper.edit(workDynamics);
    }

    @Override
    public List<WorkDynamics> pageList() {

        List<WorkDynamics> lists  = workDynamicsMapper.pageList();
        return lists;
    }


}
