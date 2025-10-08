package com.mty.travel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.Message;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.MessageService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

/**
 * @description: 留言建议控制层
 * @author: mty
 */
@RestController
@RequestMapping("message")
public class MessageController {

    // 依赖注入
    @Autowired
    private MessageService messageService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<Message> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<Message> list = messageService.queryAllByLimit(mp);
        System.out.println(list+"jkasbdhjkfhsdjkhfkhsdjkf");
        PageInfo<Message> pageInfo = new PageInfo<Message>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody Message message) {
        try {
            messageService.update(message);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }

    /**
     * 新增
     */
    @RequestMapping("add")
    public String add(@RequestBody Message message) {
        try {
            Date date = new Date();
            message.setCreateTime(date);
            messageService.insert(message);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }

    /**
     * 通过主键查询单条数据
     */
    @GetMapping("selectOne")
    public Message selectOne(Integer id) {
        return messageService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            messageService.deleteById(id);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }


    /**
     * 导出excel
     */
    @RequestMapping("/downExcel")
    public List<Message> downExcel(){
        Message message = new Message();
        return messageService.queryCondition(message);
    }


}
