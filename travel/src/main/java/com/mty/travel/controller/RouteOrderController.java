package com.mty.travel.controller;

import com.mty.travel.entity.HotelOrder;
import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.RouteOrder;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.RouteOrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.*;

/**
 * @description: 旅游路线预订控制层
 * @author: mty
 */
@RestController
@RequestMapping("routeOrder")
public class RouteOrderController {

    // 依赖注入
    @Autowired
    private RouteOrderService routeOrderService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<RouteOrder> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<RouteOrder> list = routeOrderService.queryAllByLimit(mp);
        PageInfo<RouteOrder> pageInfo = new PageInfo<RouteOrder>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody RouteOrder routeOrder) {
        try {
            routeOrderService.update(routeOrder);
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
    public String add(@RequestBody RouteOrder routeOrder) {
        try {
            Date date = new Date();
            routeOrder.setCreateTime(date);
            routeOrderService.insert(routeOrder);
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
    public RouteOrder selectOne(Integer id) {
        return routeOrderService.queryById(id);
    }


    /**
     * 判端是否已经预订
     */
    @GetMapping("isRoute")
    public List<RouteOrder> isRoute(String rid, String uid) {
        List<RouteOrder> routeOrders = new ArrayList<>();
        try {
            RouteOrder routeOrder = new RouteOrder();
            routeOrder.setRid(rid);
            routeOrder.setUid(uid);
            routeOrders = routeOrderService.queryCondition(routeOrder);
            return routeOrders;
        }catch (Exception e){
            e.printStackTrace();
            return routeOrders;
        }
    }

    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            routeOrderService.deleteById(id);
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
    public List<RouteOrder> downExcel(){
        RouteOrder routeOrder = new RouteOrder();
        return routeOrderService.queryCondition(routeOrder);
    }


}
