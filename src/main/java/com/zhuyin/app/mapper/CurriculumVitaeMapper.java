package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.CurriculumVitae;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.springframework.stereotype.Repository;

/**
 * <p>
 * 个人简历 Mapper 接口
 * </p>
 *
 * @author zhuyin
 * @since 2023-04-21
 */
@Repository
public interface CurriculumVitaeMapper extends BaseMapper<CurriculumVitae> {


    @Delete("delete from curriculum_vitae where user_id = #{param1}")
    int deleteByUserId(String userId);
}
