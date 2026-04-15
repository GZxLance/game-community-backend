package com.project.demo.controller;

import com.project.demo.entity.GameCategories;
import com.project.demo.service.GameCategoriesService;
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
 * 游戏分类：(GameCategories)表控制层
 *
 */
@RestController
@RequestMapping("/game_categories")
public class GameCategoriesController extends BaseController<GameCategories, GameCategoriesService> {

    /**
     * 游戏分类对象
     */
    @Autowired
    public GameCategoriesController(GameCategoriesService service) {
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
        GameCategories game_categories = new GameCategories();
            game_categories.setGame_categories(paramMap.get("game_categories")==null?null:String.valueOf(paramMap.get("game_categories")));
                                                                                game_categories.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(game_categories);
        System.out.println("游戏分类新增成功");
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
        GameCategories game_categories = new GameCategories();
            game_categories.setGame_categories(paramMap.get("game_categories")==null?null:String.valueOf(paramMap.get("game_categories")));
                    this.setEntity(queryMap,configMap,game_categories);
        System.out.println("游戏分类修改成功");
        return success(1);
    }


}
