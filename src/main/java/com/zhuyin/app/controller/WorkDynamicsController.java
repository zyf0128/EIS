package com.zhuyin.app.controller;
import com.zhuyin.app.entity.WorkDynamics;
import com.zhuyin.app.service.WorkDynamicsService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Date;
import java.util.List;
/**
 * @author 不解风情又何妨
 * @since 2023-04-19
 */
@Slf4j
@RestController
@RequestMapping("api/work-dynamics")
public class WorkDynamicsController {
    @Autowired
    private WorkDynamicsService workDynamicsService;
    @ApiOperation("工作动态全查")
    @RequestMapping("list")
    public Result list(){
        return Result.ok(workDynamicsService.list());
    }
    @ApiOperation("分页查询")
    @RequestMapping("pageList")
    public Result paging() {
        List<WorkDynamics> lists = workDynamicsService.pageList();
        return Result.ok(lists);
    }
    @RequestMapping("add")
    public Result add(WorkDynamics workDynamics){
        log.info("接收到一条添加 工作动态 记录的请求，请求参数为：{}", workDynamics);
        workDynamics.setCreatedTime(new Date());
         return workDynamicsService.save(workDynamics) ? Result.ok() : Result.fail();
    }
    @RequestMapping("select-by-id")
    public Result selectById(@RequestParam Integer id) {
        log.info("接收到一条按主键查询 工作动态记录的请求，请求参数为：{}", id);
        WorkDynamics working = workDynamicsService.getById(id);
        if (working == null) {
            log.info("id为{}的 工作动态不存在", id);
            return Result.fail(-1,"你要查询的数据不存在");
        }
        log.info("查询 工作记录 成功: {}", working);
        return Result.ok(0,"success",working);
    }
    @RequestMapping("delete")
    public Result add(Integer id){
        log.info("接收到一条删除工作动态 的请求，请求参数为：{}", id);
        return workDynamicsService.removeById(id) ? Result.ok() : Result.fail();
    }
    @ApiOperation("工作动态 编辑")
    @RequestMapping("edit")
    public Result edit(WorkDynamics workDynamics) {
        System.out.println("------------------------------------------");
        log.info("{}", workDynamics);
        int i = workDynamicsService.edit(workDynamics);
        return i > 0 ?  Result.ok(0, "更新成功") : Result.fail(-1, "更新失败") ;
    }
}

