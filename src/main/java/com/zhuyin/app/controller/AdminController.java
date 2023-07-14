package com.zhuyin.app.controller;


import com.zhuyin.app.entity.Admin;
import com.zhuyin.app.entity.Company;
import com.zhuyin.app.service.AdminService;
import com.zhuyin.app.service.CompanyService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 管理员信息表 前端控制器
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;


    @ApiOperation("管理员用户级联全查..")
    @RequestMapping("list")
    public Result adminList(){
        List<Admin> adminLists = adminService.listAdminWithUserByJoin();
        return Result.ok(adminLists);
    }


    @ApiOperation("管理员用户添加..")
    @RequestMapping("add")
    public Result companyAdd( @RequestBody Admin admin){

        Integer integer = adminService.adminAdd(admin);
        return integer > 0 ? Result.ok(0, "管理员用户添加成功", admin) : Result.fail(-1,"管理员用户添加失败");
    }


    @ApiOperation("管理员删除用户..")
    @RequestMapping("delete")
    public Result companyDel(@RequestParam String userId){

        log.info("接收到一个删除管理员用户的请求，参数为：{}",userId);

        Integer delete = adminService.delete(userId);
        if(delete > 0){
            return Result.ok(0,"删除成功");
        }else{
            return Result.fail(-1,"删除失败");
        }
    }

    @RequestMapping("edit")
    @ApiOperation("管理员更新控制器")
    public Result graduateUpdate( @RequestBody Admin admin){
        Integer res = adminService.updateByUserId(admin);
        return res > 0 ? Result.ok(0,"更新成功") :  Result.fail(-1,"更新失败");
    }


}

