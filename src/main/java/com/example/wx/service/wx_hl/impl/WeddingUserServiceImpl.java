package com.example.wx.service.wx_hl.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wx.entity.wx_hl.WeddingUser;
import com.example.wx.mapper.wx_hl.WeddingUserMapper;
import com.example.wx.service.wx_hl.WeddingUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


/**
* @author admin
* @description 针对表【wedding_user(婚礼小程序用户信息表)】的数据库操作Service实现
* @createDate 2025-07-30 14:02:18
*/
@Service
@RequiredArgsConstructor
public class WeddingUserServiceImpl extends ServiceImpl<WeddingUserMapper, WeddingUser>
    implements WeddingUserService {


}




