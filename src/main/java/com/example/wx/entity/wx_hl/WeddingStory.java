package com.example.wx.entity.wx_hl;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 婚礼小程序 - 新人故事时间轴（核心内容）
 * @TableName wedding_story
 */
@TableName(value ="wedding_story")
@Data
public class WeddingStory {
    /**
     * 故事唯一ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 故事标题（如“相遇那年”）
     */
    @TableField(value = "title")
    private String title;

    /**
     * 事件时间（用于时间轴排序）
     */
    @TableField(value = "event_time")
    private Date eventTime;

    /**
     * 故事详情（支持图文混排）
     */
    @TableField(value = "content")
    private String content;

    /**
     * 性别
     */
    @TableField(value = "gender")
    private Integer gender;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date createTime;
}