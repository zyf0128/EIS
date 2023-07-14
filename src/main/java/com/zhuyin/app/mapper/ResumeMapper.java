package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.Resume;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-05-12
 */
@Repository
public interface ResumeMapper extends BaseMapper<Resume> {

    int edit(Resume resume);

    @Update("update resume set resume_file =#{resumeFile}  where user_id=#{userId}")
    int updateResume(String userId, String resumeFile);

}
