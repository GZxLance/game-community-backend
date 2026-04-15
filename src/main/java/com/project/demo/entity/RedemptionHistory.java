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
 * 兑换记录：(RedemptionHistory)表实体类
 *
 */
@TableName("`redemption_history`")
@Data
@EqualsAndHashCode(callSuper = false)
public class RedemptionHistory implements Serializable {

    // RedemptionHistory编号
    @TableId(value = "redemption_history_id", type = IdType.AUTO)
    private Integer redemption_history_id;

    // 商品名称
    @TableField(value = "`product_name`")
    private String product_name;
    // 兑换币数
    @TableField(value = "`number_of_exchange_coins`")
    private Double number_of_exchange_coins;
    // 用户信息
    @TableField(value = "`user_information`")
    private Integer user_information;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 联系电话
    @TableField(value = "`contact_phone`")
    private String contact_phone;
    // 兑换日期
    @TableField(value = "`redemption_date`")
    private Timestamp redemption_date;
    // 兑换备注
    @TableField(value = "`redemption_notes`")
    private String redemption_notes;




















	    // 额外信息
    @TableField(value = "extra")
    private String extra;
	// 来源表
	@TableField(value = "source_table")
	private String source_table;
	
	// 来源ID
	@TableField(value = "source_id")
	private Integer source_id;
	
	// 来源用户ID
	@TableField(value = "source_user_id")
	private Integer source_user_id;
	


                                                    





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
