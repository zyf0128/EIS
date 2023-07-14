package com.zhuyin.app.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhuyin.app.entity.Resume;
import com.zhuyin.app.service.ResumeService;
import com.zhuyin.app.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不解风情又何妨
 * @since 2023-05-12
 */
@RestController
@RequestMapping("api/resume")
@Slf4j
public class ResumeController {
    @Autowired
    private ResumeService resumeService;

    @RequestMapping("list")
    public Result list() {
        List<Resume> list = resumeService.list();
        return Result.ok(0, "success", list);
    }

    @RequestMapping("add")
    public Result add(@RequestBody Resume resume) {
        boolean b = resumeService.add(resume);
        return b ? Result.ok() : Result.fail();
    }

    @RequestMapping("del")
    public Result del(@RequestParam Integer id) {
        log.info("接收到一个删除简历的请求");
        boolean b = resumeService.removeById(id);
        return b ? Result.ok() : Result.fail();
    }

    @RequestMapping("edit")
    public Result edit(@RequestBody Resume resume) {

        log.info("resume{}",resume);

        boolean b = resumeService.edit(resume);
        return b ? Result.ok() : Result.fail();
    }


    @RequestMapping("select-by-userId")
    public Result selectByUserId(@RequestParam String userId) {
        log.info("接收到一个按照 用户唯一标识来查询 简历的请求：参数为：{}", userId);
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<Resume>();
        queryWrapper.select("id", "user_id", "name", "gender", "age", "id_number", "nation", "mailbox", "phone", "political_outlook", "major", "education", "job_intention", "exp_salary", "resume_file", "skill", "honor", "create_time", "update_time");
        queryWrapper.eq("user_id", userId);
        Resume resume = resumeService.getOne(queryWrapper);
        return Result.ok(0, "success", resume);
    }


    @RequestMapping("updateResume")
    public Result updateResumeFile(@RequestParam  String userId,@RequestParam String resumeFile){
        log.info("userId= {}, resumeFile={} ",userId,resumeFile);
        boolean b = resumeService.updateResume(userId, resumeFile);
        return b ? Result.ok() : Result.fail();
    }
}

