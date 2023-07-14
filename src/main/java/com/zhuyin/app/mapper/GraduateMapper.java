package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.Company;
import com.zhuyin.app.entity.Graduate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 毕业生用户表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface GraduateMapper extends BaseMapper<Graduate> {

    @Delete("delete from graduate where user_id =#{param1}")
    int deleteByUserId(String userId);


    List<Graduate> listGraduateByJoin();

    @Select("select * from graduate where user_id = #{param1}")
    Graduate selectByUserId(String userId);

    int updateByUserId(Graduate graduate);
}
