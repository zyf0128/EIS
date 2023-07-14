package com.zhuyin.app.controller;
import com.zhuyin.app.entity.Slides;
import com.zhuyin.app.service.SlidesService;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
/**
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/slides")
public class SlidesController {
    @Autowired
    private SlidesService slidesService;
    @ApiOperation("轮播图列表")
    @RequestMapping("list")
    public Result list() {
        List<Slides> slidesList = slidesService.list();
        return Result.ok(slidesList);
    }
    @ApiOperation("轮播图添加")
    @RequestMapping("add")
    public Result add(String  url) {
        log.info("slides: {}",url);
        Integer add = slidesService.add(url);
        if (add > 0) {
            return Result.ok(0, "success");
        } else {
            return Result.fail();
        }
    }
    @ApiOperation("轮播图删除")
    @RequestMapping("delete")
    public Result delete(Integer id) {
        if (id == null) {
            return Result.fail(-1, "id 为 null, 删除失败！ ");
        }
        Slides c = slidesService.getById(id);
        if (c == null) {
            log.info("删除失败， 轮播图不存在");
            return Result.fail(-1, "轮播图不存在");
        } else {
            boolean b = slidesService.removeById(id);
            return b ? Result.ok(0, "success") : Result.fail(-1,"fail");
        }
    }
    @ApiOperation("轮播图编辑")
    @RequestMapping("edit")
    public Result edit(Slides slides) {
        int i = slidesService.edit(slides);
        return i > 0 ?  Result.ok(0, "更新成功") : Result.fail(-1, "更新失败") ;
    }
    @RequestMapping("select-by-id")
    public Result selectById(Integer id){
        Slides byId = slidesService.getById(id);
        return Result.ok(byId);
    }
}

