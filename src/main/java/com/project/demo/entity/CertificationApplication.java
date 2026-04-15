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
 * 认证申请：(CertificationApplication)表实体类
 *
 */
@TableName("`certification_application`")
@Data
@EqualsAndHashCode(callSuper = false)
public class CertificationApplication implements Serializable {

    // CertificationApplication编号
    @TableId(value = "certification_application_id", type = IdType.AUTO)
    private Integer certification_application_id;

    // 用户信息
    @TableField(value = "`user_information`")
    private Integer user_information;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 联系电话
    @TableField(value = "`contact_phone`")
    private String contact_phone;
    // 申请日期
    @TableField(value = "`application_date`")
    private Timestamp application_date;
    // 认证类型
    @TableField(value = "`authentication_type`")
    private String authentication_type;
    // 申请内容
    @TableField(value = "`application_content`")
    private String application_content;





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
