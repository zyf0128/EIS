package com.zhuyin.app.controller;


import com.zhuyin.app.entity.Company;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.group.InsertGroup;
import com.zhuyin.app.service.CompanyService;
import com.zhuyin.app.util.NullUtil;
import com.zhuyin.app.util.Result;
import com.zhuyin.app.util.ValidatedUtil;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 企业用户表 前端控制器
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/company")
public class CompanyController {


    @Autowired
    private CompanyService companyService;


    @ApiOperation("企业用户级联全查..")
    @RequestMapping("list")
    public Result companyList() {
        List<Company> companies = companyService.selectCompanyWithUserByJoin();
        return Result.ok(companies);
    }


    @ApiOperation("企业用户添加..")
    @RequestMapping("add")
    public Result companyAdd(@RequestBody Company company) {

        log.info("接收到一条 添加企业用户的请求， 请求参数为：{}", company);

        Integer integer = companyService.companyAdd(company);

        return integer > 0
                ? Result.ok(0, "企业用户添加成功", company)
                : Result.fail(-1, "企业用户添加失败");
    }


    @ApiOperation("企业删除用户..")
    @RequestMapping("delete")
    public Result companyDel(@RequestParam String userId) {

        log.info("接收到一个删除企业生用户的请求，参数为：{}", userId);

        Integer delete = companyService.delete(userId);
        if (delete > 0) {
            return Result.ok(0, "删除成功");
        } else {
            return Result.fail(-1, "删除失败");
        }
    }

    /*
    {
  "address": "萧山区",
  "companyName": "阿里巴巴",
  "email": "zhuyin_dsw@163.com",
  "gender": "女",
  "name": "钟龙辉",
  "phone": "13184230128",
  "user": {
    "password": "123456",
    "state": 1,
    "userId": "a301d5267b70438b8163462e0dce9110",
    "username": "alibaba"
  },
  "userId": "a301d5267b70438b8163462e0dce9110"
}
     */
    @RequestMapping("edit")
    @ApiOperation("企业更新控制器")
    public Result companyUpdate(@RequestBody Company company) {

        log.info("company{}", company);
        log.info("company.user{}", company.getUser());

        Integer res = companyService.updateByUserId(company);

        return res > 0 ? Result.ok(0, "更新成功") : Result.fail(-1, "更新失败");
    }


}

