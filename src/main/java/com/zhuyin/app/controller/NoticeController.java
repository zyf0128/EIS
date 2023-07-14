package com.zhuyin.app.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhuyin.app.entity.Notice;
import com.zhuyin.app.entity.WorkDynamics;
import com.zhuyin.app.service.NoticeService;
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
 * <p>
 * 公告通知表 前端控制器
 * </p>
 *
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/notice")
public class NoticeController {


    @Autowired
    private NoticeService noticeService;

    @ApiOperation("通知公告 分页")
    @RequestMapping("pageList")
    public Result list(){
        List<Notice> list =  noticeService.pageList();
        return Result.ok(list);
    }


    @ApiOperation("全查")
    @RequestMapping("list")
    public Result paging() {
       return Result.ok(noticeService.list());
    }


    @RequestMapping("add")
    public Result add(Notice notice){
        log.info("接收到一条添加 通知公告 记录的请求，请求参数为：{}", notice);

        notice.setCreateTime(new Date());
        notice.setUpdateTime(new Date());

        return noticeService.save(notice) ? Result.ok() : Result.fail();
    }

    @RequestMapping("select-by-id")
    public Result selectById(@RequestParam Integer id) {
        log.info("接收到一条按主键查询 通知公告 记录的请求，请求参数为：{}", id);
        Notice notice = noticeService.getById(id);

        if (notice == null) {
            log.info("id为{}的 通知公告不存在", id);
            return Result.fail(-1,"你要查询的数据不存在");
        }
        log.info("查询 通知公告 成功: {}", notice);
        return Result.ok(0,"success",notice);
    }

    @RequestMapping("delete")
    public Result add(@RequestParam  Integer id){
        log.info("接收到一条删除通知公告 的请求，请求参数为：{}", id);
        return noticeService.removeById(id) ? Result.ok() : Result.fail();
    }

    @ApiOperation("通知公告 编辑")
    @RequestMapping("edit")
    public Result edit(Notice notice) {
        System.out.println("------------------------------------------");
        log.info("{}", notice);
        int i = noticeService.edit(notice);
        return i > 0 ?  Result.ok(0, "更新成功") : Result.fail(-1, "更新失败") ;
    }

}

