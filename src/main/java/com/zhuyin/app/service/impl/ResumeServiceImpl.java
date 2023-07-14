package com.zhuyin.app.service.impl;

import com.zhuyin.app.entity.Resume;
import com.zhuyin.app.mapper.ResumeMapper;
import com.zhuyin.app.service.ResumeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhuyin.app.util.NullUtil;
import com.zhuyin.app.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-05-12
 */
@Service
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, Resume> implements ResumeService {

    @Autowired
    private ResumeMapper resumeMapper;

    @Override
    public boolean add(Resume resume) {

        if(NullUtil.isNull(resume)){
            log.warn("参数 resume 为空");
            throw new RuntimeException("参数 resume 为空");
        }
        if(NullUtil.isNull(resume.getCreateTime())){
            resume.setCreateTime(new Date());
        }
        if(NullUtil.isNull(resume.getUpdateTime())){
            resume.setUpdateTime(new Date());
        }
        int insert = resumeMapper.insert(resume);
        return insert > 0;
    }

    @Override
    public boolean edit(Resume resume) {

        int i = resumeMapper.edit(resume);

        return i > 0;
    }

    @Override
    public boolean updateResume(String userId, String resumeFile) {
        int i = resumeMapper.updateResume(userId,resumeFile);
        return i > 0;
    }
}
