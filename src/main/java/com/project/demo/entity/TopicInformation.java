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
 * 话题信息：(TopicInformation)表实体类
 *
 */
@TableName("`topic_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class TopicInformation implements Serializable {

    // TopicInformation编号
    @TableId(value = "topic_information_id", type = IdType.AUTO)
    private Integer topic_information_id;

    // 话题名称
    @TableField(value = "`topic_name`")
    private String topic_name;
    // 话题标签
    @TableField(value = "`topic_tag`")
    private String topic_tag;
    // 发布日期
    @TableField(value = "`publication_date`")
    private Timestamp publication_date;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 话题内容
    @TableField(value = "`topic_content`")
    private String topic_content;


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
