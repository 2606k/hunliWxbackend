package com.example.wx.service.hy.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wx.entity.hy.WechatUserInfo;
import com.example.wx.service.hy.WechatUserInfoService;
import com.example.wx.mapper.hy.WechatUserInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【wechat_user_info(微信用户信息表)】的数据库操作Service实现
* @createDate 2025-08-07 16:03:48
*/
@Service
public class WechatUserInfoServiceImpl extends ServiceImpl<WechatUserInfoMapper, WechatUserInfo>
    implements WechatUserInfoService{

    @Override
    public Boolean saveUserInfo(WechatUserInfo userInfo) {
        return this.save(userInfo);
    }
}




