package com.zhuyin.app.service;

import com.zhuyin.app.entity.Company;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 企业用户表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface CompanyService extends IService<Company> {


    Integer delete(String  userId);


    List<Company> selectCompanyWithUserByJoin();

    Integer companyAdd(Company company);

    Integer updateByUserId(Company company);
}
