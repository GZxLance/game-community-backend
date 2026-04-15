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
 * 帖子分类：(PostCategories)表实体类
 *
 */
@TableName("`post_categories`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PostCategories implements Serializable {

    // PostCategories编号
    @TableId(value = "post_categories_id", type = IdType.AUTO)
    private Integer post_categories_id;

    // 帖子分类
    @TableField(value = "`post_categories`")
    private String post_categories;




















	


                                                    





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
