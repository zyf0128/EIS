package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.Company;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 企业用户表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface CompanyMapper extends BaseMapper<Company> {

    @Delete("delete from company where user_id = #{param1}")
    int deleteByUserId(String userId);

    @Delete("delete from company where user_id = #{param1}")
    int deleteCompanyByUserId(String  userId);


    @Select("select * from user where user_id = #{param1}")
    Company selectByUserId(String userId);


    List<Company> selectCompanyWithUserByJoin();


    int updateByUserId(Company company);
}
