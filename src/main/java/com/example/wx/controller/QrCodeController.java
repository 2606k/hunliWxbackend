package com.example.wx.controller;

import com.example.wx.common.R;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 二维码管理控制器
 */
@RestController
@RequestMapping("/api/qrcode")
@CrossOrigin
public class QrCodeController {

    // 基础链接
    private static final String BASE_URL = "https://a.c1ns.cn/KgPY2";

    /**
     * 生成带参数的跳转链接
     * @param qq QQ号
     * @param name 姓名
     * @return 生成的链接
     */
    @PostMapping("/generate-link")
    public R<String> generateLink(@RequestParam String qq, @RequestParam String name) {
        try {
            // 参数验证
            if (qq == null || qq.trim().isEmpty()) {
                return R.error("QQ号不能为空");
            }
            if (name == null || name.trim().isEmpty()) {
                return R.error("姓名不能为空");
            }

            // 生成带参数的链接
            String encodedQq = URLEncoder.encode(qq.trim(), StandardCharsets.UTF_8);
            String encodedName = URLEncoder.encode(name.trim(), StandardCharsets.UTF_8);
            String generatedUrl = BASE_URL + "?qq=" + encodedQq + "&name=" + encodedName;

            return R.ok(generatedUrl);
        } catch (Exception e) {
            return R.error("生成链接失败: " + e.getMessage());
        }
    }

    /**
     * 生成二维码数据（返回二维码的base64编码）
     * @param qq QQ号
     * @param name 姓名
     * @return 二维码base64数据
     */
    @PostMapping("/generate-qr")
    public R<Map<String, Object>> generateQRCode(@RequestParam String qq, @RequestParam String name) {
        try {
            // 参数验证
            if (qq == null || qq.trim().isEmpty()) {
                return R.error("QQ号不能为空");
            }
            if (name == null || name.trim().isEmpty()) {
                return R.error("姓名不能为空");
            }

            // 生成带参数的链接
            String encodedQq = URLEncoder.encode(qq.trim(), StandardCharsets.UTF_8);
            String encodedName = URLEncoder.encode(name.trim(), StandardCharsets.UTF_8);
            String generatedUrl = BASE_URL + "?qq=" + encodedQq + "&name=" + encodedName;

            // 这里可以集成二维码生成库，比如ZXing
            // 暂时返回链接，前端使用JS库生成二维码
            Map<String, Object> result = new HashMap<>();
            result.put("url", generatedUrl);
            result.put("qq", qq.trim());
            result.put("name", name.trim());

            return R.ok(result);
        } catch (Exception e) {
            return R.error("生成二维码失败: " + e.getMessage());
        }
    }

    /**
     * 验证链接参数
     * @param qq QQ号
     * @param name 姓名
     * @return 验证结果
     */
    @PostMapping("/validate")
    public R<Map<String, Object>> validateParams(@RequestParam String qq, @RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        
        // QQ号验证（简单验证）
        boolean qqValid = qq != null && qq.trim().length() >= 5 && qq.trim().length() <= 11 && qq.trim().matches("\\d+");
        
        // 姓名验证
        boolean nameValid = name != null && name.trim().length() >= 1 && name.trim().length() <= 20;
        
        result.put("qqValid", qqValid);
        result.put("nameValid", nameValid);
        result.put("valid", qqValid && nameValid);
        
        if (!qqValid) {
            result.put("qqMessage", "QQ号格式不正确（5-11位数字）");
        }
        if (!nameValid) {
            result.put("nameMessage", "姓名长度应在1-20个字符之间");
        }
        
        return R.ok(result);
    }

    /**
     * 获取基础链接信息
     * @return 基础链接信息
     */
    @GetMapping("/base-info")
    public R<Map<String, Object>> getBaseInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("baseUrl", BASE_URL);
        info.put("description", "小程序跳转基础链接");
        return R.ok(info);
    }
}
