package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

/**
 * <p>
 * 用户表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface UserMapper extends BaseMapper<User> {


    @Select("select * from user " +
            "where username=#{param1}")
    User selectUserByUsername(String username);

    @Select("select * from User where user_id = #{param1}")
    User selectByUserId(String userId);


    int edit(User user);

    @Delete("delete from User where user_id = #{param1}")
    int deleteByUserId(String userId);


    int updateByUserId(User user);


    int updateByUsername(String username, String password);
}
