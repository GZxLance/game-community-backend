package com.project.demo.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 社区帖子：(CommunityPost)表实体类
 *
 */
@TableName("`community_post`")
@Data
@EqualsAndHashCode(callSuper = false)
public class CommunityPost implements Serializable {

    // CommunityPost编号
    @TableId(value = "community_post_id", type = IdType.AUTO)
    private Integer community_post_id;

    // 帖子标题
    @TableField(value = "`post_title`")
    private String post_title;
    // 帖子分类
    @TableField(value = "`post_categories`")
    private String post_categories;
    // 发布日期
    @TableField(value = "`publish_date`")
    private Timestamp publish_date;
    // 发布用户
    @TableField(value = "`publish_user`")
    private Integer publish_user;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 内容描述
    @TableField(value = "`content_description`")
    private String content_description;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;

    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;



    // 审核回复
    @TableField(value = "examine_reply")
    private String examine_reply;












	


                                                    





    // 创建用户
    @TableField(value = "create_by")
    private Integer create_by;
    
	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
