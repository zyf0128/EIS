package com.zhuyin.app.server;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * @author zhuyin
 */
@Slf4j
@RequestMapping("api/file")
public class FileUploadServer {


    @SneakyThrows
    @RequestMapping("upload")
    public static String  upload( MultipartFile file){
        log.info("被调用了。。。。");

        String time = String.valueOf(System.currentTimeMillis());
        // 目标路径desc = D:/upload/123456789MyFile.jpg
        File desc = new File("D:/JavaCode/EIS/target/classes/public/file" + time + file.getOriginalFilename());
        // 如果目标目录不存在则创建一个
        log.info(desc.getParentFile().mkdirs() ? "创建目标目录成功..." : "目标目录已存在...");
        // 上传文件到目标路径
        file.transferTo(desc);
        String url = "http://localhost:5257/file"+ time + file.getOriginalFilename();
        return url;
    }
    /**
     * 测试：文件下载
     * <p>
     * http://localhost:8082/api/file/download?avatar=abc.jpg
     *
     * @param filePath  文件路径
     * @return 文件下载必须返回一个ResponseEntity的实例
     */
    @SneakyThrows
    @RequestMapping("download")
    public ResponseEntity<byte[]> download(@RequestParam String filePath) {

         File file   =  new File(filePath );

        if (!file.exists()) {
            throw new FileNotFoundException("要下载的文件不存在");
        }

        byte[] bytes = FileUtils.readFileToByteArray(file);

        // 获取响应头
        HttpHeaders headers = new HttpHeaders();

        headers.setContentDispositionFormData("attachment", "file"+System.currentTimeMillis());

        // 以八位字节流的形式下载附件
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        return new ResponseEntity<>(bytes, headers, HttpStatus.CREATED);
    }
}
