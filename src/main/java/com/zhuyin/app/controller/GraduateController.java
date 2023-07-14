package com.zhuyin.app.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.service.GraduateService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/graduate")
public class GraduateController {
    @Autowired
    private GraduateService graduateService;

    @ApiOperation("毕业生用户全查..")
    @RequestMapping("list")
    public Result graduateList() {
        List<Graduate> graduates = graduateService.graduateList();
        return Result.ok(graduates);
    }

    @ApiOperation("毕业生用户添加..")
    @RequestMapping("add")
    public Result graduateAdd(@RequestBody Graduate graduate) {
        Integer integer = graduateService.graduateAdd(graduate);
        return integer > 0 ? Result.ok(0, "用户添加成功", graduate) : Result.fail(-1, "用户添加失败");
    }

    @ApiOperation("毕业生删除")
    @RequestMapping("delete")
    public Result graduateDelete(@RequestParam String userId) {
        log.info("接收到一个删除毕业生用户的请求，参数为：{}", userId);
        Integer delete = graduateService.delete(userId);
        if (delete > 0) {
            return Result.ok(0, "删除成功");
        } else {
            return Result.fail(-1, "删除失败");
        }
    }

    @RequestMapping("edit")
    @ApiOperation("毕业生用户更新")
    public Result companyUpdate(@RequestBody Graduate graduate) {
        Integer res = graduateService.updateByUserId(graduate);
        return res > 0 ? Result.ok(0, "更新成功") : Result.fail(-1, "更新失败");
    }

    @RequestMapping("getByUserId")
    public Result selectByUserId(String userId) {
        QueryWrapper<Graduate> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.select("id", "user_id", "real_name", "gender", "phone", "email", "profession", "emp_class", "grade");
        Graduate one = graduateService.getOne(queryWrapper);
        return Result.ok(0, "success", one);
    }

    @RequestMapping("update")
    public Result update(@RequestBody Graduate graduate) {
        boolean b = graduateService.updateById(graduate);
        return b ? Result.ok() : Result.fail();
    }
}

