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
 * 游戏百科：(GameEncyclopedia)表实体类
 *
 */
@TableName("`game_encyclopedia`")
@Data
@EqualsAndHashCode(callSuper = false)
public class GameEncyclopedia implements Serializable {

    // GameEncyclopedia编号
    @TableId(value = "game_encyclopedia_id", type = IdType.AUTO)
    private Integer game_encyclopedia_id;

    // 游戏名称
    @TableField(value = "`game_title`")
    private String game_title;
    // 游戏分类
    @TableField(value = "`game_categories`")
    private String game_categories;
    // 发行日期
    @TableField(value = "`date_of_issue`")
    private Timestamp date_of_issue;
    // 游戏发行商
    @TableField(value = "`game_publisher`")
    private String game_publisher;
    // 下载链接
    @TableField(value = "`download_link`")
    private String download_link;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 内容介绍
    @TableField(value = "`content_introduction`")
    private String content_introduction;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;
















	


                                                    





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
