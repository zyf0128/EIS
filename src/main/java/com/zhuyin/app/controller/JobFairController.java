package com.zhuyin.app.controller;
import com.zhuyin.app.entity.JobFair;
import com.zhuyin.app.service.JobFairService;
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
 * @author 不解风情又何妨
 * @since 2023-04-24
 */
@Slf4j
@RestController
@RequestMapping("api/job-fair")
public class JobFairController {
    @Autowired
    private JobFairService jobFairService;
    @ApiOperation("招聘会全产")
    @RequestMapping("list")
    public Result list(){
        List<JobFair> list = jobFairService.list();
        return Result.ok(0,"success", list);
    }
    @ApiOperation("招聘会分页")
    @RequestMapping("pageList")
    public Result pageList(){
        List<JobFair> list = jobFairService.pageList();
        return Result.ok(0,"success", list);
    }
    @ApiOperation("招聘会添加")
    @RequestMapping("add")
    public Result add(@RequestBody JobFair jobFair){
        int i = jobFairService.add(jobFair);
        return i > 0 ? Result.ok(0, "插入成功！") : Result.fail(-1, "插入失败！");
    }
    @ApiOperation("招聘会删除")
    @RequestMapping("delete")
    public Result delete(@RequestParam Integer id){
        boolean b = jobFairService.removeById(id);
        return b ? Result.ok() : Result.fail();
    }
    @ApiOperation("招聘会更新")
    @RequestMapping("edit")
    public Result update (@RequestBody JobFair jobFair){
        log.info("接收到 一个 更新 jobFair 招聘会表的请求：");
        log.info("参数： {}", jobFair);
        Boolean b = jobFairService.edit(jobFair);
        return b ?  Result.ok() : Result.fail();
    }
    @ApiOperation("招聘会按主键查询")
    @RequestMapping("select-by-id")
    public Result selectById(@RequestParam Integer id){
        JobFair byId = jobFairService.getById(id);
        return Result.ok(byId);
    }
}

