package com.project.demo.controller;

import com.alibaba.fastjson.JSON;
import com.project.demo.entity.Slides;
import com.project.demo.service.SlidesService;

import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Map;
import java.util.List;
import com.alibaba.fastjson.JSONObject;

/**
 * 轮播图：(Slides)表控制层
 */
@RestController
@RequestMapping("slides")
public class SlidesController extends BaseController<Slides, SlidesService> {
    /**
     * 服务对象
     */
    @Autowired
    public SlidesController(SlidesService service) {
        setService(service);
    }

    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
            Map<String,Object> addMap = service.readBody(request.getReader());
        if (addMap.get("title")==null){
            throw new IllegalArgumentException("标题不能为空");
        }
        addMap.remove("create_time");
        addMap.remove("update_time");
        this.service.insert(addMap);
            System.out.println("轮播图新增成功");
        return success(1);
    }

    @PostMapping("/set")
    @Transactional
    public Map<String, Object> set(HttpServletRequest request) throws IOException {
        Map<String,String> query = this.service.readQuery(request);
        Map<String,String> config = this.service.readConfig(request);
        Map<String,Object> body = this.service.readBody(request.getReader());
        this.service.update(query, config, body);
        return success(1);
    }

    @RequestMapping(value = "/del")
    @Transactional
    public Map<String, Object> del(HttpServletRequest request) {
        Map<String,String> query = service.readQuery(request);
        Map<String,String> config = service.readConfig(request);
        this.service.delete(query, config);
        return success(1);
    }

    @RequestMapping("/get_obj")
    public Map<String, Object> obj(HttpServletRequest request) {
        List resultList = service.selectBaseList(service.select(service.readQuery(request), service.readConfig(request)));
        if (resultList.size() > 0) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("obj",resultList.get(0));
            return success(jsonObject);
        } else {
            return success(null);
        }
    }

}


