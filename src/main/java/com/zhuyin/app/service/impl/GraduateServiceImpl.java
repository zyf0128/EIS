package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.*;
import com.zhuyin.app.mapper.CurriculumVitaeMapper;
import com.zhuyin.app.mapper.EmploymentInfoMapper;
import com.zhuyin.app.mapper.GraduateMapper;
import com.zhuyin.app.mapper.UserMapper;
import com.zhuyin.app.service.GraduateService;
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
 * 毕业生用户表 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@Service
public class GraduateServiceImpl extends ServiceImpl<GraduateMapper, Graduate> implements GraduateService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private GraduateMapper graduateMapper;


    @Autowired
    EmploymentInfoMapper employmentInfoMapper;


    @Autowired
    CurriculumVitaeMapper curriculumVitaeMapper;



    /*
     毕业生用户添加流程：
     判断手机号是否为空：
     1. 插入用户表： 将毕业生的手机号作为默认账号和密码传入；
     2. 插入毕业生表：
     3. 插入简历表
     4. 插入就业信息表
      */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer graduateAdd(Graduate graduate) {

        User user = graduate.getUser();

        // 加密后的手机号作为密码
        user.setPassword(Md5Util.encrypt(user.getPassword()));
        String userId = UuidUtil.uuid();
        user.setUserId(userId);
        user.setCreateTime(new Date());
        user.setType("graduate");
        user.setState(0);
        user.setAvatar("http://localhost:5257/img1681800319029DM_20230418102144_002.jpg");

        // 插入user
        int i = userMapper.insert(user);
        if (i <= 0) {
            throw new RuntimeException("（user）插入失败");
        }

        // ------ 装配graduate
        graduate.setUserId(userId);
        if (NullUtil.isNull(graduate.getRealName())) {
            throw new RuntimeException("真实姓名不可为空");
        }
        // 检查邮件的格式
        EmailCheckUtil.checkEmail(graduate.getEmail());
        // 检查 手机号码的格式
        PhoneUtil.check(graduate.getPhone());

        /*
        插入 graduate
         */
        int i1 = graduateMapper.insert(graduate);

        if (i1 <= 0) {
            throw new RuntimeException("graduate 插入失败");
        }



        EmploymentInfo employmentInfo = new EmploymentInfo();
        employmentInfo.setUserId(userId);

        employmentInfo.setCreateTime(new Date());
        employmentInfo.setUpdateTime(new Date());

        /*
        插入 就业信息表
         */
        int i2 = employmentInfoMapper.insert(employmentInfo);

        if (i2 <= 0) {
            throw new RuntimeException("就业信息 employmentInfo 插入失败， 整体回滚");
        }

        CurriculumVitae curriculumVitae = new CurriculumVitae();
        curriculumVitae.setUserId(userId);
        curriculumVitae.setFullName(graduate.getRealName());

        curriculumVitae.setCreateTime(new Date());
        curriculumVitae.setUpdateTime(new Date());

        /*
        插入一条 简历 记录
         */
        int i3 = curriculumVitaeMapper.insert(curriculumVitae);

        if (i3 <= 0) {
            throw new RuntimeException("简历  curriculumVitae 插入失败， 整体回滚");
        }

        return 1;
    }

    /**
     * 级联查询 graduate 和 user 表 信息
     * @return 数据
     */
    @Override
    public List<Graduate> graduateList() {
        List<Graduate> graduates = graduateMapper.listGraduateByJoin();
        log.info("graduate: {}",graduates);
        return graduates;
    }

    /*
    删除 user graduate employment_info 简历表 curriculum_vitae
     */
    @Transactional
    @Override
    public Integer delete(String userId) {
        if (userId == null) {
            log.warn("参数异常。 company.id 不可为空");
            return -2;
        }
        Graduate g = graduateMapper.selectByUserId(userId);
        if (NullUtil.isNull(g)) {
            log.info("用户不存在");
            return -1;
        }

        /*
        1. 删除 graduate
         */
        int i = userMapper.deleteByUserId(userId);
        if(i <= 0){
            throw new RuntimeException("user 删除失败");
        }

        /*
        2. 删除 employment_info
         */
        int i1 = employmentInfoMapper.deleteByUserId(userId);
        if(i1 <= 0){
            throw new RuntimeException("employment_info 表删除失败");
        }

        /*
        3. 删除 graduate
         */
        int i2 = graduateMapper.deleteByUserId(userId);

        if(i2 <= 0){
            throw new RuntimeException("graduate 删除失败");
        }
        /*
        删除 curriculum_vitae 简历表
         */
        int i3 = curriculumVitaeMapper.deleteByUserId(userId);
        if(i3 <= 0){
            throw new RuntimeException("简历表 curriculum_vitae 删除失败！");
        }

        return 1;
    }


    /*
    1. 更新 graduate
    2. 更新 user
     */
    @Override
    public Integer updateByUserId(Graduate graduate) {

        log.info("接收到一条更新 毕业生用户信息的请求， 参数为：graduate:{} ", graduate);

        if (NullUtil.isNull(graduate)) {
            log.info("参数 company 不可以为null ");
            throw new RuntimeException("参数 graduate.id 不可以为null");
        }

        if (NullUtil.isNull(graduate.getUser())) {
            log.info("参数 company.user 不可以为null ");
            throw new RuntimeException("参数 company.user 不可以为null");
        }

        /*
        1. 更新user表
        */
        User user = graduate.getUser();
        int i = userMapper.updateByUserId(user);
        if (i <= 0) {
            throw new RuntimeException("user 更新失败！");
        }


        // 检查 电话号码的格式
        PhoneUtil.check(graduate.getPhone());

        // 检查邮件的格式
        if (!EmailCheckUtil.checkEmail(graduate.getEmail())) {
            log.info("邮件格式不正确");
        }

         /*
        2. 更新 company 表
         */
        int i1 = graduateMapper.updateByUserId(graduate);

        if (i1 < 0) {
            throw new RuntimeException("graduate 更新失败");
        }

        return 1;
    }


}
