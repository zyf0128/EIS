package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.Company;
import com.zhuyin.app.entity.User;
import com.zhuyin.app.mapper.CompanyMapper;
import com.zhuyin.app.mapper.UserMapper;
import com.zhuyin.app.service.CompanyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.*;
import io.swagger.models.auth.In;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * <p>
 * 企业用户表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@Service
public class CompanyServiceImpl extends ServiceImpl<CompanyMapper, Company> implements CompanyService {

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private UserMapper userMapper;


    /*
      1. 删除 user 表
     2. 删除 company 表
     */
    @Transactional
    @Override
    public Integer delete(String userId) {
        if (userId == null) {
            log.warn("参数异常。 company.id 不可为空");
            return -2;
        }
        Company c = companyMapper.selectByUserId(userId);
        if (NullUtil.isNull(c)) {
            log.info("用户不存在");
            return -1;
        }

        int i = userMapper.deleteByUserId(userId);
        if(i <= 0){
            throw new RuntimeException("删除 user 表失败");
        }

        int i2 = companyMapper.deleteCompanyByUserId(userId);
        if(i2 <= 0){
            throw new RuntimeException("company 表删除失败 ");
        }

        // 删除成功
        return 1;
    }


    /**
     * 级联查询 企业表 和 用户表
     *
     * @return 返回 数据
     */
    @Override
    public List<Company> selectCompanyWithUserByJoin() {
        List<Company> companies = companyMapper.selectCompanyWithUserByJoin();
        log.info("{}", companies);
        return companies;
    }

    /*
    1. 插入 user
    2. 插入company
     */
    @Transactional
    @Override
    public Integer companyAdd(Company company) {



        User user = company.getUser();

        // 加密后的手机号作为密码
        user.setPassword(Md5Util.encrypt(user.getPassword()));
        String userId = UuidUtil.uuid();
        user.setUserId(userId);
        user.setCreateTime(new Date());
        user.setType("company");
        user.setState(0);
        user.setAvatar("http://localhost:5257/img1681800319029DM_20230418102144_002.jpg");

        // 插入 user
        int i = userMapper.insert(user);
        if (i <= 0) {
            throw new RuntimeException("（user）插入失败");
        }

        // 装配  company
        company.setUserId(userId);
        EmailCheckUtil.checkEmail(company.getEmail());
        PhoneUtil.check(company.getPhone());
        if (NullUtil.isNull(company.getCompanyName())) {
            throw new RuntimeException("公司名称为空");
        }

        // 插入company
        int i2 = companyMapper.insert(company);
        if (i2 <= 0) {
            throw new RuntimeException("（company）插入失败");
        }
        return 1;
    }

    /*
    1. 更新company 表数据
    2. 更新 user 表数据
     */
    @Transactional
    @Override
    public Integer updateByUserId(Company company) {

        log.info("接收到一条更新 企业用户信息的请求， 参数为：company:{} ", company);

        if (NullUtil.isNull(company)) {
            log.info("参数 company 不可以为null ");
            throw new RuntimeException("参数 graduate.id 不可以为null");
        }

        if (NullUtil.isNull(company.getUser())) {
            log.info("参数 company.user 不可以为null ");
            throw new RuntimeException("参数 company.user 不可以为null");
        }
        /*
        1. 更新user表
        */
        User user = company.getUser();
        int i = userMapper.updateByUserId(user);
        if (i <= 0) {
            throw new RuntimeException("user 更新失败！");
        }

        // 检查联系人姓名
        if (NullUtil.isNull(company.getName())) {
            log.info("联系人不可为空");
            throw new RuntimeException("联系人不可为空");
        }
        // 检查联系人姓名
        if (NullUtil.isNull(company.getCompanyName())) {
            log.info("公司名称不可为空");
            throw new RuntimeException("公司名称不可为空");
        }
        // 检查 电话号码的格式
        PhoneUtil.check(company.getPhone());
        // 检查邮件的格式
        if (!EmailCheckUtil.checkEmail(company.getEmail())) {
            log.info("邮件格式不正确");
        }

         /*
        2. 更新 company 表
         */
        int i1 = companyMapper.updateByUserId(company);

        if (i1 < 0) {
            throw new RuntimeException("company 更新失败");
        }
        return 1;
    }
}
