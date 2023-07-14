package com.zhuyin.app.controller;

import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.entity.User;
import com.zhuyin.app.service.GraduateService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhuyin
 */
@RequestMapping("api/data")
@RestController
public class TestDataController {

    @Autowired
    private GraduateService graduateService;

    @ApiOperation("批量插入信息")
    @RequestMapping("insert")
    public Result insert() {

        for (int i = 0; i < 10; i++) {
            String s = "lilei"+i;
            graduateService.graduateAdd(
                    new Graduate(
                            "李磊",
                            "男",
                            "134890"+i+"6528",
                            s+"@163.com",
                            "计算机科学与技术",
                            "计算机一班",
                            "2019",
                            new User(s, s)
                    )
            );
        }
        return Result.ok();
    }
}


