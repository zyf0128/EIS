package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.EmploymentInfo;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.mapper.EmploymentInfoMapper;
import com.zhuyin.app.mapper.GraduateMapper;
import com.zhuyin.app.service.EmploymentInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.NullUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 就业信息 服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@Service
public class EmploymentInfoServiceImpl extends ServiceImpl<EmploymentInfoMapper, EmploymentInfo> implements EmploymentInfoService {
    @Autowired
    private EmploymentInfoMapper employmentInfoMapper;

    @Autowired
    private GraduateMapper graduateMapper;



    @Override
    public List<EmploymentInfo> selectWithGraduateByJoin() {
        return employmentInfoMapper.selectWithGraduateByJoin();
    }

    @Transactional
    @Override
    public int edit( EmploymentInfo employmentInfo) {


        /*
        1. 更新 employment 表
        2。 更新 graduate 表
         */
        Graduate graduate = employmentInfo.getGraduate();

        int i = graduateMapper.updateByUserId(graduate);
        if(i <= 0){
            throw new RuntimeException("graduate 更新失败！");
        }

        // 更新一下更新时间
        employmentInfo.setUpdateTime(new Date());

        int i1 = employmentInfoMapper.updateByUserId(employmentInfo);
        if(i1 <= 0){
            throw new RuntimeException("employment 更新失败！" );
        }

        return 1;
    }
}
