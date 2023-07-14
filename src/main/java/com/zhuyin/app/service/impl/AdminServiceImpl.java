package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.Admin;
import com.zhuyin.app.entity.Company;
import com.zhuyin.app.entity.User;
import com.zhuyin.app.mapper.AdminMapper;
import com.zhuyin.app.mapper.UserMapper;
import com.zhuyin.app.service.AdminService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 管理员信息表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 级联查询管理员用户和用户数据
     * @return 数据
     */
    @Override
    public List<Admin> listAdminWithUserByJoin() {
        List<Admin>  admins = adminMapper.listAdminWithByJoin();
        log.info("Admins{}",admins);
        return admins;
    }


    /*
    1. 插入 user
    2. 插入 admin
     */
    @Transactional
    @Override
    public Integer adminAdd(Admin admin) {

        // 装配 用户
        User user = admin.getUser();
        // 加密后的手机号作为密码
        user.setPassword(Md5Util.encrypt(user.getPassword()));
        String userId = UuidUtil.uuid();

        user.setUserId(userId);
        user.setCreateTime(new Date());
        user.setType("admin");
        user.setState(0);
        user.setAvatar("http://localhost:5257/img1681800319029DM_20230418102144_002.jpg");

        // 插入 user
        int i = userMapper.insert(user);
        if (i <= 0) {
            throw new RuntimeException("（user）插入失败");
        }

        // 检查手机号格式
        PhoneUtil.check(admin.getPhone());
        EmailCheckUtil.checkEmail(admin.getEmail());
        admin.setUserId(userId);

        // 插入 admin
        int i2 = adminMapper.insert(admin);

        if(i2 <= 0){
            throw new RuntimeException("admin 插入失败");
        }

//        标识成功
        return 1;
    }

    /*
    删除 user
    删除 admin
     */
    @Transactional
    @Override
    public Integer delete(String userId) {

        Admin admin = adminMapper.selectByUserId(userId);
        if(admin == null){
            throw new RuntimeException("用户不存在， 无法删除！");
        }

        int i = adminMapper.deleteByUserId(userId);
        if(i <= 0){
            throw new RuntimeException("admin 删除失败");
        }

        int i2 = userMapper.deleteByUserId(userId);
        if(i2 <= 0){
            throw new RuntimeException("user 删除失败！");
        }
        return 1;
    }

    /*
    更新 user
    更新 admin
     */
    @Transactional
    @Override
    public Integer updateByUserId(Admin admin) {

        log.info("admin: {}",admin);

        int i = adminMapper.edit(admin);

        if(i <= 0){
            throw new RuntimeException("更新 admin 失败");
        }

        int i1 = userMapper.updateByUserId(admin.getUser());

        if(i1 <= 0){
            throw new RuntimeException("更新 user 失败， 数据正在回滚！");
        }

        return 1;
    }

}
