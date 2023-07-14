package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.EmploymentInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 就业信息 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface EmploymentInfoMapper extends BaseMapper<EmploymentInfo> {


    /**
     * 按照 userId 删除 用户信息表
     */
    @Delete("delete from employment_info where user_id = #{param1}")
    int deleteByUserId(String userId);

    List<EmploymentInfo> selectWithGraduateByJoin();

    int updateByUserId(EmploymentInfo employmentInfo);
}
