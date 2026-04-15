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
 * 举报反馈：(ReportAndFeedback)表实体类
 *
 */
@TableName("`report_and_feedback`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ReportAndFeedback implements Serializable {

    // ReportAndFeedback编号
    @TableId(value = "report_and_feedback_id", type = IdType.AUTO)
    private Integer report_and_feedback_id;

    // 举报标题
    @TableField(value = "`report_title`")
    private String report_title;
    // 用户信息
    @TableField(value = "`user_information`")
    private Integer user_information;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 举报日期
    @TableField(value = "`date_of_report`")
    private Timestamp date_of_report;
    // 举报内容
    @TableField(value = "`report_content`")
    private String report_content;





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
