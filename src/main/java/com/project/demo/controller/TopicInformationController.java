package com.project.demo.controller;

import com.project.demo.entity.TopicInformation;
import com.project.demo.service.TopicInformationService;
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
 * 话题信息：(TopicInformation)表控制层
 *
 */
@RestController
@RequestMapping("/topic_information")
public class TopicInformationController extends BaseController<TopicInformation, TopicInformationService> {

    /**
     * 话题信息对象
     */
    @Autowired
    public TopicInformationController(TopicInformationService service) {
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
        TopicInformation topic_information = new TopicInformation();
            topic_information.setTopic_name(paramMap.get("topic_name")==null?null:String.valueOf(paramMap.get("topic_name")));
                            topic_information.setTopic_tag(paramMap.get("topic_tag")==null?null:String.valueOf(paramMap.get("topic_tag")));
                            if (paramMap.get("publication_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publication_date" )))) {
            String timStr = String.valueOf(paramMap.get("publication_date" ));
            topic_information.setPublication_date(parseToTimestamp(timStr));
        } else {
            topic_information.setPublication_date(null);
        }
                            topic_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            topic_information.setTopic_content(paramMap.get("topic_content")==null?null:String.valueOf(paramMap.get("topic_content")));
                        topic_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        topic_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        topic_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                                                topic_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(topic_information);
        System.out.println("话题信息新增成功");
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
        TopicInformation topic_information = new TopicInformation();
            topic_information.setTopic_name(paramMap.get("topic_name")==null?null:String.valueOf(paramMap.get("topic_name")));
                    topic_information.setTopic_tag(paramMap.get("topic_tag")==null?null:String.valueOf(paramMap.get("topic_tag")));
                    if (paramMap.get("publication_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publication_date" )))) {
            String timStr = String.valueOf(paramMap.get("publication_date" ));
            topic_information.setPublication_date(parseToTimestamp(timStr));
        } else {
            topic_information.setPublication_date(null);
        }
                    topic_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    topic_information.setTopic_content(paramMap.get("topic_content")==null?null:String.valueOf(paramMap.get("topic_content")));
                topic_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        topic_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        topic_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            this.setEntity(queryMap,configMap,topic_information);
        System.out.println("话题信息修改成功");
        return success(1);
    }


}
