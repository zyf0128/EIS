package com.zhuyin.app.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhuyin.app.entity.Admin;
import com.zhuyin.app.entity.Company;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.entity.User;
import com.zhuyin.app.mapper.AdminMapper;
import com.zhuyin.app.mapper.CompanyMapper;
import com.zhuyin.app.mapper.GraduateMapper;
import com.zhuyin.app.mapper.UserMapper;
import com.zhuyin.app.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.Md5Util;
import com.zhuyin.app.util.NullUtil;
import com.zhuyin.app.util.UuidUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private GraduateMapper graduateMapper;

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private AdminMapper adminMapper;

    @Transactional
    @Override
    public int insert(User user) {
        if (NullUtil.isNull(user)) {
            log.info("user 为空");
            return -1;
        }
        if (NullUtil.isNull(user.getType())) {
            log.info("用户类型type 为空");
            return -1;
        }
        if (NullUtil.isNull(user.getUsername())) {
            log.info("用户类型username 为空");
            return -1;
        }
        if (NullUtil.isNull(user.getPassword())) {
            log.info("用户类型password 为空");
            return -1;
        }

        // 将密码加密
        user.setPassword(Md5Util.encrypt(user.getPassword()));

        //登录状态设置为 0 未登录
        user.setState(0);
        //设置 注册时间
        user.setCreateTime(new Date());
        //使用 uuid 生成 用户唯一标识
        String uuid = UuidUtil.uuid();
        user.setUserId(uuid);

        int flag = -1;
        switch (user.getType()) {
            case "graduate":
                Graduate g = new Graduate();
                g.setUserId(uuid);
                flag = graduateMapper.insert(g);
                break;
            case "company":
                Company c = new Company();
                c.setUserId(uuid);
                flag = companyMapper.insert(c);
                break;
            case "admin":
                log.info("接收到一条 添加 admin 的请求");
                Admin a = new Admin();
                a.setUserId(uuid);
                flag = adminMapper.insert(a);
                break;
        }

        user.setAvatar("http://localhost:5257/image/avatar.png");
        int insert = userMapper.insert(user);
        if(flag > 0 && insert > 0){
            return  1;
        }
        return -1;
    }


    @Override
    public User login(String username, String password) {

        User user = userMapper.selectUserByUsername(username);


        if (NullUtil.isNull(user)) {

            User u = new User();
            u.setUsername("用户不存在");
            u.setId(-1);
            return u;
        }

        String encrypt = Md5Util.encrypt(password);

        if (encrypt != null && !encrypt.equals(user.getPassword())) {
            User u = new User();
            u.setId(-2);
            u.setUsername("登录失败， 账号或者密码不正确");
            return u;
        }
        // 登录成功 ： 将 毕业生的敏感信息设置为空之后 返回
        user.setPassword(null);
        // 修改登录状态为 ：1 已登录
        user.setState(1);

        return user;
    }

    @Transactional
    @Override
    public int delete(User user) {

        if(user == null){
            log.info("user 为空");
            return -1;
        }
        if(user.getId() == null){
            return -1;
        }

        User u = userMapper.selectByUserId(user.getUserId());

        if(NullUtil.isNull(u)){
            log.info("要删除的用户不存在");
            return -1;
        }
        int flag = -1;
        switch (user.getType()) {
            case "graduate":
                flag =  graduateMapper.deleteByUserId(user.getUserId());
                break;
            case "company":
                flag =  companyMapper.deleteByUserId(user.getUserId());
                break;
            case "admin":
                flag =   adminMapper.deleteByUserId(user.getUserId());
                break;
        }

        if(flag > 0 &&  userMapper.deleteById(user) > 0 ){
            return 1;
         }
        return -1;
    }

    /**
     * 更新 用户信息
     * @param user 用户信息
     * @return 更新用户信息
     */
    @Override
    public boolean edit(User user) {
       int i =  userMapper.edit(user);
       return i > 0;
    }

    @Override
    public Page<User> paging(Integer page, Integer limit) {

        // 构建MP的分页实例
        Page<User> p = new Page<>(page, limit);
        Page<User> userPage = userMapper.selectPage(p, null);

        // 获取分页信息
        log.info("当前第几页: {}", userPage.getCurrent());
        log.info("每页多少条: {}", userPage.getSize());
        log.info("一共多少页: {}", userPage.getPages());
        log.info("一共多少条: {}", userPage.getTotal());
        log.info("是否有上一页: {}", userPage.hasPrevious());
        log.info("是否有下一页: {}", userPage.hasNext());
        log.info("数据: {}", userPage.getRecords());

        return userPage;

    }

    @Override
    public Boolean updateByUserName(String username, String password) {
        password = Md5Util.encrypt(password);
        int i = userMapper.updateByUsername(username,password);
        return i > 0;
    }


}
