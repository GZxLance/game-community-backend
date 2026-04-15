package com.project.demo.controller;

import com.project.demo.entity.PostCategories;
import com.project.demo.service.PostCategoriesService;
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
 * 帖子分类：(PostCategories)表控制层
 *
 */
@RestController
@RequestMapping("/post_categories")
public class PostCategoriesController extends BaseController<PostCategories, PostCategoriesService> {

    /**
     * 帖子分类对象
     */
    @Autowired
    public PostCategoriesController(PostCategoriesService service) {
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
        PostCategories post_categories = new PostCategories();
            post_categories.setPost_categories(paramMap.get("post_categories")==null?null:String.valueOf(paramMap.get("post_categories")));
                                                                                post_categories.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(post_categories);
        System.out.println("帖子分类新增成功");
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
        PostCategories post_categories = new PostCategories();
            post_categories.setPost_categories(paramMap.get("post_categories")==null?null:String.valueOf(paramMap.get("post_categories")));
                    this.setEntity(queryMap,configMap,post_categories);
        System.out.println("帖子分类修改成功");
        return success(1);
    }


}
