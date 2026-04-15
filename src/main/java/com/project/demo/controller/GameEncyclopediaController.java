package com.project.demo.controller;

import com.project.demo.entity.GameEncyclopedia;
import com.project.demo.service.GameEncyclopediaService;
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
 * 游戏百科：(GameEncyclopedia)表控制层
 *
 */
@RestController
@RequestMapping("/game_encyclopedia")
public class GameEncyclopediaController extends BaseController<GameEncyclopedia, GameEncyclopediaService> {

    /**
     * 游戏百科对象
     */
    @Autowired
    public GameEncyclopediaController(GameEncyclopediaService service) {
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
        GameEncyclopedia game_encyclopedia = new GameEncyclopedia();
            game_encyclopedia.setGame_title(paramMap.get("game_title")==null?null:String.valueOf(paramMap.get("game_title")));
                            game_encyclopedia.setGame_categories(paramMap.get("game_categories")==null?null:String.valueOf(paramMap.get("game_categories")));
                            if (paramMap.get("date_of_issue" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("date_of_issue" )))) {
            String timStr = String.valueOf(paramMap.get("date_of_issue" ));
            game_encyclopedia.setDate_of_issue(parseToTimestamp(timStr));
        } else {
            game_encyclopedia.setDate_of_issue(null);
        }
                            game_encyclopedia.setGame_publisher(paramMap.get("game_publisher")==null?null:String.valueOf(paramMap.get("game_publisher")));
                            game_encyclopedia.setDownload_link(paramMap.get("download_link")==null?null:String.valueOf(paramMap.get("download_link")));
                            game_encyclopedia.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            game_encyclopedia.setContent_introduction(paramMap.get("content_introduction")==null?null:String.valueOf(paramMap.get("content_introduction")));
                        game_encyclopedia.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        game_encyclopedia.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        game_encyclopedia.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                                                game_encyclopedia.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(game_encyclopedia);
        System.out.println("游戏百科新增成功");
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
        GameEncyclopedia game_encyclopedia = new GameEncyclopedia();
            game_encyclopedia.setGame_title(paramMap.get("game_title")==null?null:String.valueOf(paramMap.get("game_title")));
                    game_encyclopedia.setGame_categories(paramMap.get("game_categories")==null?null:String.valueOf(paramMap.get("game_categories")));
                    if (paramMap.get("date_of_issue" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("date_of_issue" )))) {
            String timStr = String.valueOf(paramMap.get("date_of_issue" ));
            game_encyclopedia.setDate_of_issue(parseToTimestamp(timStr));
        } else {
            game_encyclopedia.setDate_of_issue(null);
        }
                    game_encyclopedia.setGame_publisher(paramMap.get("game_publisher")==null?null:String.valueOf(paramMap.get("game_publisher")));
                    game_encyclopedia.setDownload_link(paramMap.get("download_link")==null?null:String.valueOf(paramMap.get("download_link")));
                    game_encyclopedia.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    game_encyclopedia.setContent_introduction(paramMap.get("content_introduction")==null?null:String.valueOf(paramMap.get("content_introduction")));
                game_encyclopedia.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        game_encyclopedia.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        game_encyclopedia.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            this.setEntity(queryMap,configMap,game_encyclopedia);
        System.out.println("游戏百科修改成功");
        return success(1);
    }


}
