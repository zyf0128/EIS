package com.zhuyin.app.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhuyin.app.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
public interface UserService extends IService<User> {

    int insert(User user);

    User login(String username, String password);

    int delete(User user);

    boolean edit(User user);

    Page<User> paging(Integer page, Integer limit);

    Boolean updateByUserName(String username, String password);

}
