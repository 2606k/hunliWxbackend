package com.example.wx.service.hy;

import com.example.wx.entity.hy.WechatUserInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author admin
* @description 针对表【wechat_user_info(微信用户信息表)】的数据库操作Service
* @createDate 2025-08-07 16:03:48
*/
public interface WechatUserInfoService extends IService<WechatUserInfo> {

    Boolean saveUserInfo(WechatUserInfo userInfo);

}
