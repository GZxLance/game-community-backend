package com.project.demo.controller;

import com.project.demo.entity.RedemptionHistory;
import com.project.demo.service.RedemptionHistoryService;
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
 * 兑换记录：(RedemptionHistory)表控制层
 *
 */
@RestController
@RequestMapping("/redemption_history")
public class RedemptionHistoryController extends BaseController<RedemptionHistory, RedemptionHistoryService> {

    /**
     * 兑换记录对象
     */
    @Autowired
    public RedemptionHistoryController(RedemptionHistoryService service) {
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
        RedemptionHistory redemption_history = new RedemptionHistory();
            redemption_history.setProduct_name(paramMap.get("product_name")==null?null:String.valueOf(paramMap.get("product_name")));
                            redemption_history.setNumber_of_exchange_coins(paramMap.get("number_of_exchange_coins")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_exchange_coins"))));
                            redemption_history.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                            redemption_history.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            redemption_history.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                            if (paramMap.get("redemption_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("redemption_date" )))) {
            String timStr = String.valueOf(paramMap.get("redemption_date" ));
            redemption_history.setRedemption_date(parseToTimestamp(timStr));
        } else {
            redemption_history.setRedemption_date(null);
        }
                            redemption_history.setRedemption_notes(paramMap.get("redemption_notes")==null?null:String.valueOf(paramMap.get("redemption_notes")));
                            redemption_history.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        redemption_history.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        redemption_history.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        redemption_history.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                redemption_history.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(redemption_history);
        String sql = "SELECT MAX(redemption_history_id) AS max FROM "+"`redemption_history`";
        Integer max = service.selectBaseCount(sql);
        sql = ("SELECT count(*) as count FROM `regular_user` INNER JOIN `redemption_history` ON regular_user.contact_phone=redemption_history.contact_phone WHERE regular_user.number_of_game_coins < redemption_history.number_of_exchange_coins AND redemption_history.redemption_history_id="+max).replaceAll("&#60;","<");
        Integer count = service.selectBaseCount(sql);
        if(count>0){
            sql = "delete from "+"redemption_history"+" WHERE "+"redemption_history_id"+" ="+max;
            service.deleteBaseSql(sql);
            return error(30000,"游戏毕不足!");
        }
        sql = "UPDATE `regular_user` INNER JOIN `redemption_history` ON regular_user.contact_phone=redemption_history.contact_phone SET regular_user.number_of_game_coins= regular_user.number_of_game_coins - redemption_history.number_of_exchange_coins WHERE redemption_history.redemption_history_id="+max;
        service.updateBaseSql(sql);
        System.out.println("兑换记录新增成功");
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
        RedemptionHistory redemption_history = new RedemptionHistory();
            redemption_history.setProduct_name(paramMap.get("product_name")==null?null:String.valueOf(paramMap.get("product_name")));
                    redemption_history.setNumber_of_exchange_coins(paramMap.get("number_of_exchange_coins")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_exchange_coins"))));
                    redemption_history.setUser_information(paramMap.get("user_information")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_information"))));
                    redemption_history.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    redemption_history.setContact_phone(paramMap.get("contact_phone")==null?null:String.valueOf(paramMap.get("contact_phone")));
                    if (paramMap.get("redemption_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("redemption_date" )))) {
            String timStr = String.valueOf(paramMap.get("redemption_date" ));
            redemption_history.setRedemption_date(parseToTimestamp(timStr));
        } else {
            redemption_history.setRedemption_date(null);
        }
                    redemption_history.setRedemption_notes(paramMap.get("redemption_notes")==null?null:String.valueOf(paramMap.get("redemption_notes")));
                    redemption_history.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        redemption_history.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        redemption_history.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
            this.setEntity(queryMap,configMap,redemption_history);
        System.out.println("兑换记录修改成功");
        return success(1);
    }


}
