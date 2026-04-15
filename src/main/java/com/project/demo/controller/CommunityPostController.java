package com.project.demo.controller;

import com.project.demo.entity.CommunityPost;
import com.project.demo.service.CommunityPostService;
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
 * 社区帖子：(CommunityPost)表控制层
 *
 */
@RestController
@RequestMapping("/community_post")
public class CommunityPostController extends BaseController<CommunityPost, CommunityPostService> {

    /**
     * 社区帖子对象
     */
    @Autowired
    public CommunityPostController(CommunityPostService service) {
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
        CommunityPost community_post = new CommunityPost();
            community_post.setPost_title(paramMap.get("post_title")==null?null:String.valueOf(paramMap.get("post_title")));
                            community_post.setPost_categories(paramMap.get("post_categories")==null?null:String.valueOf(paramMap.get("post_categories")));
                            if (paramMap.get("publish_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publish_date" )))) {
            String timStr = String.valueOf(paramMap.get("publish_date" ));
            community_post.setPublish_date(parseToTimestamp(timStr));
        } else {
            community_post.setPublish_date(null);
        }
                            community_post.setPublish_user(paramMap.get("publish_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("publish_user"))));
                            community_post.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            community_post.setContent_description(paramMap.get("content_description")==null?null:String.valueOf(paramMap.get("content_description")));
                        community_post.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        community_post.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        community_post.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
        community_post.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        community_post.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
                                                                community_post.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(community_post);
        System.out.println("社区帖子新增成功");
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
        CommunityPost community_post = new CommunityPost();
            community_post.setPost_title(paramMap.get("post_title")==null?null:String.valueOf(paramMap.get("post_title")));
                    community_post.setPost_categories(paramMap.get("post_categories")==null?null:String.valueOf(paramMap.get("post_categories")));
                    if (paramMap.get("publish_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publish_date" )))) {
            String timStr = String.valueOf(paramMap.get("publish_date" ));
            community_post.setPublish_date(parseToTimestamp(timStr));
        } else {
            community_post.setPublish_date(null);
        }
                    community_post.setPublish_user(paramMap.get("publish_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("publish_user"))));
                    community_post.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    community_post.setContent_description(paramMap.get("content_description")==null?null:String.valueOf(paramMap.get("content_description")));
                community_post.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        community_post.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        community_post.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
        community_post.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        community_post.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
            this.setEntity(queryMap,configMap,community_post);
        System.out.println("社区帖子修改成功");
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
        CommunityPost community_post = service.findOne(queryMap);

        if (community_post!=null) {
            // 更新审核状态
            community_post.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),community_post);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}
