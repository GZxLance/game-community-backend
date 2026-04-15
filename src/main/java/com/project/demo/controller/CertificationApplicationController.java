package com.project.demo.controller;

import com.project.demo.entity.CertificationApplication;
import com.project.demo.service.CertificationApplicationService;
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
 * 认证申请：(CertificationApplication)表控制层
 *
 */
@RestController
@RequestMapping("/certification_application")
public class CertificationApplicationController extends BaseController<CertificationApplication, CertificationApplicationService> {

    /**
     * 认证申请对象
     */
    @Autowired
    public CertificationApplicationController(CertificationApplicationService service) {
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
        CertificationApplication certification_application = new CertificationApplication();
            certification_application.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                            certification_application.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            certification_application.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                            if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            certification_application.setApplication_date(parseToTimestamp(timStr));
        } else {
            certification_application.setApplication_date(null);
        }
                            certification_application.setAuthentication_type(paramMap.get("authentication_type")==null?null:String.valueOf(paramMap.get("authentication_type")));
                            certification_application.setApplication_content(paramMap.get("application_content")==null?null:String.valueOf(paramMap.get("application_content")));
                        certification_application.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        certification_application.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
                                                                certification_application.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(certification_application);
        System.out.println("认证申请新增成功");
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
        CertificationApplication certification_application = new CertificationApplication();
            certification_application.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                    certification_application.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    certification_application.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                    if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            certification_application.setApplication_date(parseToTimestamp(timStr));
        } else {
            certification_application.setApplication_date(null);
        }
                    certification_application.setAuthentication_type(paramMap.get("authentication_type")==null?null:String.valueOf(paramMap.get("authentication_type")));
                    certification_application.setApplication_content(paramMap.get("application_content")==null?null:String.valueOf(paramMap.get("application_content")));
                certification_application.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        certification_application.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
            this.setEntity(queryMap,configMap,certification_application);
        System.out.println("认证申请修改成功");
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
        CertificationApplication certification_application = service.findOne(queryMap);

        if (certification_application!=null) {
            // 更新审核状态
            certification_application.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),certification_application);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}
