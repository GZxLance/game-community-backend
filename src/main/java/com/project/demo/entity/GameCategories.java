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
 * 游戏分类：(GameCategories)表实体类
 *
 */
@TableName("`game_categories`")
@Data
@EqualsAndHashCode(callSuper = false)
public class GameCategories implements Serializable {

    // GameCategories编号
    @TableId(value = "game_categories_id", type = IdType.AUTO)
    private Integer game_categories_id;

    // 游戏分类
    @TableField(value = "`game_categories`")
    private String game_categories;




















	


                                                    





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
