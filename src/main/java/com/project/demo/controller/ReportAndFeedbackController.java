package com.project.demo.controller;

import com.project.demo.entity.ReportAndFeedback;
import com.project.demo.service.ReportAndFeedbackService;
import com.alibaba.fastjson.JSON;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;


/**
 * 举报反馈：(ReportAndFeedback)表控制层
 *
 */
@RestController
@RequestMapping("/report_and_feedback")
public class ReportAndFeedbackController extends BaseController<ReportAndFeedback, ReportAndFeedbackService> {

    /**
     * 举报反馈对象
     */
    @Autowired
    public ReportAndFeedbackController(ReportAndFeedbackService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        ReportAndFeedback report_and_feedback = new ReportAndFeedback();
            report_and_feedback.setReport_title(paramMap.get("report_title")==null?null:String.valueOf(paramMap.get("report_title")));
                            report_and_feedback.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                            report_and_feedback.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            if (paramMap.get("date_of_report" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("date_of_report" )))) {
            String timStr = String.valueOf(paramMap.get("date_of_report" ));
            report_and_feedback.setDate_of_report(parseToTimestamp(timStr));
        } else {
            report_and_feedback.setDate_of_report(null);
        }
                            report_and_feedback.setReport_content(paramMap.get("report_content")==null?null:String.valueOf(paramMap.get("report_content")));
                        report_and_feedback.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        report_and_feedback.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
                                                                report_and_feedback.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(report_and_feedback);
        System.out.println("举报反馈新增成功");
        return success(1);
    }

    @PostMapping("/set")
    @Transactional
    public Map<String, Object> set(HttpServletRequest request) throws IOException {
        Map<String,String> queryMap = service.readQuery(request);
        Map<String,String> configMap = service.readConfig(request);
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        ReportAndFeedback report_and_feedback = new ReportAndFeedback();
            report_and_feedback.setReport_title(paramMap.get("report_title")==null?null:String.valueOf(paramMap.get("report_title")));
                    report_and_feedback.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                    report_and_feedback.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    if (paramMap.get("date_of_report" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("date_of_report" )))) {
            String timStr = String.valueOf(paramMap.get("date_of_report" ));
            report_and_feedback.setDate_of_report(parseToTimestamp(timStr));
        } else {
            report_and_feedback.setDate_of_report(null);
        }
                    report_and_feedback.setReport_content(paramMap.get("report_content")==null?null:String.valueOf(paramMap.get("report_content")));
                report_and_feedback.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        report_and_feedback.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
            this.setEntity(queryMap,configMap,report_and_feedback);
        System.out.println("举报反馈修改成功");
        return success(1);
    }


    /**
     * 修改审核状态
     *
     * @param id          要修改的记录ID
     * @param newState    新的审核状态
     * @return 提示信息：审核成功/失败
     */
    @Transactional
    @GetMapping("/update_examine_state")
    public String updateExamineState(Long id, String newState) throws IOException {
        // 检查传入的状态是否合法
        if (!newState.equals("未审核") && !newState.equals("已通过") && !newState.equals("未通过")) {
            return "非法的审核状态";
        }

        Map<String,String> queryMap = new HashMap<>();
        queryMap.put("id",String.valueOf(id));
        // 根据ID查找记录
        ReportAndFeedback report_and_feedback = service.findOne(queryMap);

        if (report_and_feedback!=null) {
            // 更新审核状态
            report_and_feedback.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),report_and_feedback);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}
