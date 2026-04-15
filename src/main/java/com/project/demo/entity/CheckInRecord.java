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
 * 签到记录：(CheckInRecord)表实体类
 *
 */
@TableName("`check_in_record`")
@Data
@EqualsAndHashCode(callSuper = false)
public class CheckInRecord implements Serializable {

    // CheckInRecord编号
    @TableId(value = "check_in_record_id", type = IdType.AUTO)
    private Integer check_in_record_id;

    // 用户信息
    @TableField(value = "`user_information`")
    private Integer user_information;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 联系电话
    @TableField(value = "`contact_phone`")
    private String contact_phone;
    // 签到日期
    @TableField(value = "`check_in_date`")
    private Timestamp check_in_date;
    // 签到备注
    @TableField(value = "`check_in_notes`")
    private String check_in_notes;




















	


                                                    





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
