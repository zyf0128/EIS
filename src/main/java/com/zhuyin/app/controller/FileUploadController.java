package com.zhuyin.app.controller;

import com.zhuyin.app.server.FileUploadServer;
import com.zhuyin.app.util.Result;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * @author zhuyin
 */
@Slf4j
@Controller
@RequestMapping("/api/file")
public class FileUploadController {

    /**
     * 测试：文件上传
     *
     * @param file 头像，必须为MultipartFile
     * @return 响应数据 返回文件访问的地址
     */
    @SneakyThrows
    @ResponseBody
    @ApiOperation("文件上传接口")
    @PostMapping("upload")
    public Result upload(@RequestParam MultipartFile file) {
        // 文件上传的接口
        String url = FileUploadServer.upload(file);

        return Result.ok(0, "上传文件成功...",url);
    }

}
