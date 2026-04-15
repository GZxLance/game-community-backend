package com.project.demo.controller;

import com.project.demo.entity.BenefitsMall;
import com.project.demo.service.BenefitsMallService;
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
 * 福利商城：(BenefitsMall)表控制层
 *
 */
@RestController
@RequestMapping("/benefits_mall")
public class BenefitsMallController extends BaseController<BenefitsMall, BenefitsMallService> {

    /**
     * 福利商城对象
     */
    @Autowired
    public BenefitsMallController(BenefitsMallService service) {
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
        BenefitsMall benefits_mall = new BenefitsMall();
            benefits_mall.setProduct_name(paramMap.get("product_name")==null?null:String.valueOf(paramMap.get("product_name")));
                            benefits_mall.setNumber_of_exchange_coins(paramMap.get("number_of_exchange_coins")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_exchange_coins"))));
                            if (paramMap.get("publication_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publication_date" )))) {
            String timStr = String.valueOf(paramMap.get("publication_date" ));
            benefits_mall.setPublication_date(parseToTimestamp(timStr));
        } else {
            benefits_mall.setPublication_date(null);
        }
                            benefits_mall.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            benefits_mall.setRedemption_instructions(paramMap.get("redemption_instructions")==null?null:String.valueOf(paramMap.get("redemption_instructions")));
                        benefits_mall.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        benefits_mall.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        benefits_mall.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            benefits_mall.setRedemption_history_limit_times(paramMap.get("redemption_history_limit_times")==null?null:String.valueOf(paramMap.get("redemption_history_limit_times")));
                                                                    benefits_mall.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(benefits_mall);
        System.out.println("福利商城新增成功");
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
        BenefitsMall benefits_mall = new BenefitsMall();
            benefits_mall.setProduct_name(paramMap.get("product_name")==null?null:String.valueOf(paramMap.get("product_name")));
                    benefits_mall.setNumber_of_exchange_coins(paramMap.get("number_of_exchange_coins")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_exchange_coins"))));
                    if (paramMap.get("publication_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("publication_date" )))) {
            String timStr = String.valueOf(paramMap.get("publication_date" ));
            benefits_mall.setPublication_date(parseToTimestamp(timStr));
        } else {
            benefits_mall.setPublication_date(null);
        }
                    benefits_mall.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    benefits_mall.setRedemption_instructions(paramMap.get("redemption_instructions")==null?null:String.valueOf(paramMap.get("redemption_instructions")));
                benefits_mall.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        benefits_mall.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        benefits_mall.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            benefits_mall.setRedemption_history_limit_times(paramMap.get("redemption_history_limit_times")==null?null:String.valueOf(paramMap.get("redemption_history_limit_times")));
                this.setEntity(queryMap,configMap,benefits_mall);
        System.out.println("福利商城修改成功");
        return success(1);
    }


}
