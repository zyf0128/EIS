package com.zhuyin.app.mapper;

import com.zhuyin.app.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 * 管理员信息表 Mapper 接口
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Repository
public interface AdminMapper extends BaseMapper<Admin> {

    /**
     * 按照 用户ID 删除 admin 用户
     * @param userId 用户ID 唯一标识
     * @return 受影响的行
     */
    @Delete("delete from admin where user_id = #{param1}")
    int deleteByUserId(String userId);


    List<Admin> listAdminWithByJoin();

    @Select("select * from admin where user_id = #{param}")
    Admin selectByUserId(String userId);

    /**
     * 管理员 更新
     * @param admin 管理员用户实体
     * @return 返回执行结果
     */
    int edit(Admin admin);
}
