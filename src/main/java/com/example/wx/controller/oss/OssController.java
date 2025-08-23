package com.example.wx.controller.oss;


import com.example.wx.common.MinioUtil;
import com.example.wx.common.R;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;


/**
 * 文件上传 控制层
 */
@RestController
@RequestMapping("/oss")
public class OssController {

    private final MinioUtil minioUtil;

    public OssController(MinioUtil minioUtil) {
        this.minioUtil = minioUtil;
    }

    @PostMapping("/upload")
    public R<String> uploadByMinio(@RequestParam("file") MultipartFile file) throws IOException{
        if (file.isEmpty()) {
            return R.error("上传文件为空");
        }
        InputStream inputStream = null;
        try {
            inputStream = file.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String fileName = file.getOriginalFilename();
        String contentType = file.getContentType();
        String remoteFilePath = minioUtil.uploadFile(inputStream, fileName, contentType);
        // 返回成功结果
        return R.ok(remoteFilePath);
    }


}
