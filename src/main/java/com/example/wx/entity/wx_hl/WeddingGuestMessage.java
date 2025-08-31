package com.example.wx.entity.wx_hl;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 婚礼小程序 - 来宾互动留言（提交即展示，无需审核）
 * @TableName wedding_guest_message
 */
@TableName(value ="wedding_guest_message")
@Data
public class WeddingGuestMessage {
    /**
     * 留言唯一ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 留言人姓名（匿名可空）
     */
    @TableField(value = "name")
    private String name;

    /**
     * 留言内容（来宾祝福）
     */
    @TableField(value = "content")
    private String content;

    /**
     * 留言昵称
     */
    @TableField(value = "nick_name")
    private String nickName;

    /**
     * 留言头像
     */
    @TableField(value = "avatar_url")
    private String avatarUrl;

    /**
     * 提交时间
     */
    @TableField(value = "submit_time")
    private Date submitTime;
}