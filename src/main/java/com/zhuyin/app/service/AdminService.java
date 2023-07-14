package com.zhuyin.app.service;

import com.zhuyin.app.entity.Admin;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhuyin.app.entity.Company;

import java.util.List;

/**
 * <p>
 * 管理员信息表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface AdminService extends IService<Admin> {

    List<Admin> listAdminWithUserByJoin();

    Integer adminAdd(Admin admin);


    Integer delete(String userId);

    Integer updateByUserId(Admin admin);
}
