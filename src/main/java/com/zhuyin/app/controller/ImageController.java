package com.zhuyin.app.controller;


import com.zhuyin.app.entity.Image;
import com.zhuyin.app.server.ImageUploadServer;
import com.zhuyin.app.util.Result;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 图片上传信息 持久化表 前端控制器
 * </p>
 *
 * @author zhuyin
 * @since 2023-04-13
 */
@Slf4j
@RestController
@RequestMapping("api/image")
public class ImageController {


    /**
     * 图片上传接口
     * @param file 图片文件
     * @return 返回图片的路径等信息
     */
    @SneakyThrows
    @ResponseBody
    @RequestMapping("/upload")
    public Result upload(@RequestParam MultipartFile file) {
        log.info("调用图片上传服务");
        //  调用 图片上传服务
        Image data = ImageUploadServer.upload(file);

        return Result.ok(0, "上传文件成功...",data);
    }

}

