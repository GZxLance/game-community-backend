package com.project.demo.controller;

import com.project.demo.entity.CheckInRecord;
import com.project.demo.service.CheckInRecordService;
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
 * 签到记录：(CheckInRecord)表控制层
 *
 */
@RestController
@RequestMapping("/check_in_record")
public class CheckInRecordController extends BaseController<CheckInRecord, CheckInRecordService> {

    /**
     * 签到记录对象
     */
    @Autowired
    public CheckInRecordController(CheckInRecordService service) {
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
        CheckInRecord check_in_record = new CheckInRecord();
            check_in_record.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                            check_in_record.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            check_in_record.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                            if (paramMap.get("check_in_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("check_in_date" )))) {
            String timStr = String.valueOf(paramMap.get("check_in_date" ));
            check_in_record.setCheck_in_date(parseToTimestamp(timStr));
        } else {
            check_in_record.setCheck_in_date(null);
        }
                            check_in_record.setCheck_in_notes(paramMap.get("check_in_notes")==null?null:String.valueOf(paramMap.get("check_in_notes")));
                                                                                check_in_record.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(check_in_record);
        System.out.println("签到记录新增成功");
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
        CheckInRecord check_in_record = new CheckInRecord();
            check_in_record.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                    check_in_record.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    check_in_record.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                    if (paramMap.get("check_in_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("check_in_date" )))) {
            String timStr = String.valueOf(paramMap.get("check_in_date" ));
            check_in_record.setCheck_in_date(parseToTimestamp(timStr));
        } else {
            check_in_record.setCheck_in_date(null);
        }
                    check_in_record.setCheck_in_notes(paramMap.get("check_in_notes")==null?null:String.valueOf(paramMap.get("check_in_notes")));
                    this.setEntity(queryMap,configMap,check_in_record);
        System.out.println("签到记录修改成功");
        return success(1);
    }


}
