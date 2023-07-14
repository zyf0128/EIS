package com.zhuyin.app.server;

import com.zhuyin.app.entity.Image;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * @author zhuyin
 */
@Slf4j
public class ImageUploadServer {

    @SneakyThrows
    public static Image upload(MultipartFile image) {

        log.info("正在上传图片....");

        String time = String.valueOf(System.currentTimeMillis());

        // 目标路径desc = D:/upload/123456789MyFile.jpg
        File desc = new File("D:/JavaCode/EIS/target/classes/public/image/img" + time + image.getOriginalFilename());

        // 如果目标目录不存在则创建一个
        log.info(desc.getParentFile().mkdirs() ? "创建目标目录成功..." : "目标目录已存在...");

        // 上传文件到目标路径
        image.transferTo(desc);

        String url = "http://localhost:5257/image/img" + time + image.getOriginalFilename();

        log.info("上传图片完成...., 返回 Image 实体 ");

        Image img = new Image();
        //  给 url   href  alt 属性赋值
        img.setUrl(url);
        img.setHref("");
        img.setAlt("");
        // 返回  Image 实体
        return img;
    }
}
