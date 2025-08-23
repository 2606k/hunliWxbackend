package com.example.wx.controller.wx_hl;


import com.example.wx.common.R;
import com.example.wx.entity.wx_hl.WeddingGuestMessage;
import com.example.wx.service.wx_hl.WeddingGuestMessageService;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/wedding/message")
public class WeddingGuestMessageController {
    private final WeddingGuestMessageService messageService;

    public WeddingGuestMessageController(WeddingGuestMessageService messageService) {
        this.messageService = messageService;
    }

    // 来宾提交留言（自动设置提交时间）
    @PostMapping("/submit")
    public R<WeddingGuestMessage> submitMessage(@RequestBody WeddingGuestMessage message) {
        message.setSubmitTime(new Date());
        return messageService.save(message) 
                ? R.ok(message) 
                : R.error("留言失败");
    }

    // 查询所有留言（前端展示，按时间倒序）
    @GetMapping("/list")
    public R<List<WeddingGuestMessage>> listMessage() {
        List<WeddingGuestMessage> list = messageService.list();
        list.sort((a, b) -> b.getSubmitTime().compareTo(a.getSubmitTime()));
        return R.ok(list);
    }
}