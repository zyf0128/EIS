package com.zhuyin.app.service;

import com.zhuyin.app.entity.EmploymentInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 就业信息 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface EmploymentInfoService extends IService<EmploymentInfo> {
//    Integer updateByEmploymentInfoId(EmploymentInfo employmentInfo);

    List<EmploymentInfo> selectWithGraduateByJoin();


    int edit(EmploymentInfo employmentInfo);
}
