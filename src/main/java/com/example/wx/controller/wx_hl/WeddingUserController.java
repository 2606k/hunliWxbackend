package com.example.wx.controller.wx_hl;



import com.example.wx.common.R;
import com.example.wx.entity.wx_hl.WeddingUser;
import com.example.wx.mapper.wx_hl.WeddingUserMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 用户信息控制器
 */
@RestController
@RequestMapping("/user")
public class WeddingUserController {

    private final WeddingUserMapper userMapper;

    public WeddingUserController(WeddingUserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 保存用户信息
     * @param userInfo 用户信息
     * @return 保存结果
     */
    @PostMapping("/save")
    public R<Long> saveUserInfo(@RequestBody Map<String, Object> userInfo) {
        try {
            WeddingUser user = new WeddingUser();
            user.setNickName((String) userInfo.get("nickName"));
            user.setAvatarUrl((String) userInfo.get("avatarUrl"));
            userMapper.insert(user);
            return R.ok(user.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("保存用户信息失败: " + e.getMessage());
        }
    }


}