package com.mty.travel.controller;

import com.mty.travel.entity.RouteOrder;
import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.SceneOrder;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.SceneOrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.*;

/**
 * @description: 景点预订信息控制层
 * @author: mty
 */
@RestController
@RequestMapping("sceneOrder")
public class SceneOrderController {

    // 依赖注入
    @Autowired
    private SceneOrderService sceneOrderService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<SceneOrder> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<SceneOrder> list = sceneOrderService.queryAllByLimit(mp);
        PageInfo<SceneOrder> pageInfo = new PageInfo<SceneOrder>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody SceneOrder sceneOrder) {
        try {
            sceneOrderService.update(sceneOrder);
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
    public String add(@RequestBody SceneOrder sceneOrder) {
        try {
            Date date = new Date();
            sceneOrder.setCreateTime(date);
            sceneOrderService.insert(sceneOrder);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }

    /**
     * 判端是否已经预订
     */
    @GetMapping("isScence")
    public List<SceneOrder> isScence(String sid, String uid) {
        List<SceneOrder> sceneOrders = new ArrayList<>();
        try {
            SceneOrder sceneOrder = new SceneOrder();
            sceneOrder.setSid(sid);
            sceneOrder.setUid(uid);
            sceneOrders = sceneOrderService.queryCondition(sceneOrder);
            return sceneOrders;
        }catch (Exception e){
            e.printStackTrace();
            return sceneOrders;
        }
    }

    /**
     * 通过主键查询单条数据
     */
    @GetMapping("selectOne")
    public SceneOrder selectOne(Integer id) {
        return sceneOrderService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            sceneOrderService.deleteById(id);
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
    public List<SceneOrder> downExcel(){
        SceneOrder sceneOrder = new SceneOrder();
        return sceneOrderService.queryCondition(sceneOrder);
    }


}
