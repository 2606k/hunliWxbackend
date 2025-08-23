package com.example.wx.entity.wx_hl;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 婚礼小程序用户信息表
 * @TableName wedding_user
 */
@TableName(value ="wedding_user")
@Data
public class WeddingUser {
    /**
     * 用户唯一ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户昵称
     */
    @TableField(value = "nick_name")
    private String nickName;

    /**
     * 头像URL
     */
    @TableField(value = "avatar_url")
    private String avatarUrl;
}