package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.WorkDynamics;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 工作动态表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-19
 */
@Repository
public interface WorkDynamicsMapper extends BaseMapper<WorkDynamics> {


    int edit(WorkDynamics workDynamics);


    @Select("select  * from work_dynamics limit 10")
    List<WorkDynamics> pageList();


}
