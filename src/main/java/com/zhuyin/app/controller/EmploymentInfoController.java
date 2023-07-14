package com.zhuyin.app.controller;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhuyin.app.entity.EmploymentInfo;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.service.EmploymentInfoService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
/**
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/empInfo")
public class EmploymentInfoController {
    @Autowired
    private EmploymentInfoService employmentInfoService;

    @RequestMapping("list")
    @ApiOperation("毕业生用户信息+就业信息 联查")
    public Result empInfoList() {
        List<EmploymentInfo> employmentInfos = employmentInfoService.selectWithGraduateByJoin();
        return Result.ok(0,"查询成功",employmentInfos);
    }

    @ApiOperation("就业信息的更新")
    @RequestMapping("edit")
    public Result edit(@RequestBody EmploymentInfo employmentInfo){
        log.info("接收到一个 更新 就业信息的请求： {}",employmentInfo);
        int i = employmentInfoService.edit(employmentInfo);
        if(i > 0){
            return Result.ok();
        }else {
            return Result.fail();
        }
    }
    @RequestMapping("getByUserId")
    public Result selectByUserId(String userId) {
        QueryWrapper<EmploymentInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.select("id","user_id", "number", "employment_direction", "employment_company", "jobs", "employment_time", "employment_salary", "create_time"," update_time");
        EmploymentInfo one = employmentInfoService.getOne(queryWrapper);
        return Result.ok(0, "success", one);
    }

    @RequestMapping("updateById")
    public Result updateById(@RequestBody EmploymentInfo employmentInfo){

        //直接使用 封装好的 更新方法
        boolean b = employmentInfoService.updateById(employmentInfo);

        return b ? Result.ok() : Result.fail();
    }

}

