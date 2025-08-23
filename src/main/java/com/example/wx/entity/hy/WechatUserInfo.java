package com.example.wx.entity.hy;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 微信用户信息表
 * @TableName wechat_user_info
 */
@TableName(value ="wechat_user_info")
@Data
public class WechatUserInfo {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 姓名
     */
    @TableField(value = "name")
    private String name;

    /**
     * 所属企业（带@格式）
     */
    @TableField(value = "company")
    private String company;

    /**
     * 来源
     */
    @TableField(value = "source")
    private String source;

    /**
     * 企业名称
     */
    @TableField(value = "enterprise_name")
    private String enterpriseName;

    /**
     * 实名
     */
    @TableField(value = "real_name")
    private String realName;

    /**
     * 职务
     */
    @TableField(value = "position")
    private String position;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 头像
     */
    @TableField(value = "pic")
    private String pic;
}