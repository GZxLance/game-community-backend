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
 * 福利商城：(BenefitsMall)表实体类
 *
 */
@TableName("`benefits_mall`")
@Data
@EqualsAndHashCode(callSuper = false)
public class BenefitsMall implements Serializable {

    // BenefitsMall编号
    @TableId(value = "benefits_mall_id", type = IdType.AUTO)
    private Integer benefits_mall_id;

    // 商品名称
    @TableField(value = "`product_name`")
    private String product_name;
    // 兑换币数
    @TableField(value = "`number_of_exchange_coins`")
    private Double number_of_exchange_coins;
    // 发布日期
    @TableField(value = "`publication_date`")
    private Timestamp publication_date;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 兑换须知
    @TableField(value = "`redemption_instructions`")
    private String redemption_instructions;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 兑换限制次数
	@TableField(value = "redemption_history_limit_times")
	private String redemption_history_limit_times;
	
	


                                                    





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
