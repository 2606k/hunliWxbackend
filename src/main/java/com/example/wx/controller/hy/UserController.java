package com.example.wx.controller.hy;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wx.common.R;
import com.example.wx.entity.hy.WechatUserInfo;
import com.example.wx.service.hy.WechatUserInfoService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {

    private  WechatUserInfoService userInfoService;

    public UserController(WechatUserInfoService wechatUserInfoService) {
        this.userInfoService = wechatUserInfoService;
    }

    /**
     * 保存用户信息
     * @param wechatUserInfo 用户信息
     * @return 保存结果
     */
    @PostMapping("/add")
    public R<Boolean> saveUserInfo(@RequestBody WechatUserInfo wechatUserInfo) {
        return userInfoService.save(wechatUserInfo) ? R.ok(true) : R.error("保存失败");
    }


    /**
     * 保存用户信息
     * @param wechatUserInfo 用户信息
     * @return 保存结果
     */
    @PostMapping("/update")
    public R<Boolean> updateUserInfo(@RequestBody WechatUserInfo wechatUserInfo) {
        return userInfoService.updateById(wechatUserInfo) ? R.ok(true) : R.error("修改失败");
    }

    @GetMapping("/{id}")
    public R<WechatUserInfo> updateUserInfo(@PathVariable Long id) {
        return R.ok(userInfoService.getById(id));
    }


    @DeleteMapping("/{id}")
    public R<Boolean> deleteUserInfo(@PathVariable Long id) {
        return userInfoService.removeById(id) ? R.ok(true) : R.error("删除失败");
    }

    @GetMapping("/list")
    public R<Page<WechatUserInfo>> list(@RequestParam("page") Integer page,
                                        @RequestParam("limit") Integer limit) {
        Page<WechatUserInfo> pages = userInfoService.page(new Page<>(page, limit));
        return R.ok(pages);
    }
}
