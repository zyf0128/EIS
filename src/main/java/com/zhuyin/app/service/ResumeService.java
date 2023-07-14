package com.zhuyin.app.service;

import com.zhuyin.app.entity.Resume;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-05-12
 */
public interface ResumeService extends IService<Resume> {

    boolean add(Resume resume);

    boolean edit(Resume resume);

    boolean  updateResume(String userId, String resumeFile);
}
