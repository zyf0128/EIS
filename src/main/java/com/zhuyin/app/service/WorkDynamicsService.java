package com.zhuyin.app.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhuyin.app.entity.Notice;
import com.zhuyin.app.entity.WorkDynamics;
import com.baomidou.mybatisplus.extension.service.IService;
import org.aspectj.weaver.ast.Not;

import java.util.List;

/**
 * <p>
 * 工作动态表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-19
 */
public interface WorkDynamicsService extends IService<WorkDynamics> {

    Page<WorkDynamics> paging(long current, long size);

    int edit(WorkDynamics workDynamics);

    List<WorkDynamics> pageList();

}
