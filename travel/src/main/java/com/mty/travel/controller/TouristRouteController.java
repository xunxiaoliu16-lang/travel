package com.mty.travel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.TouristRoute;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.TouristRouteService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

/**
 * @description: 旅游线路控制层
 * @author: mty
 */
@RestController
@RequestMapping("touristRoute")
public class TouristRouteController {

    // 依赖注入
    @Autowired
    private TouristRouteService touristRouteService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<TouristRoute> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<TouristRoute> list = touristRouteService.queryAllByLimit(mp);
        PageInfo<TouristRoute> pageInfo = new PageInfo<TouristRoute>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody TouristRoute touristRoute) {
        try {
            touristRouteService.update(touristRoute);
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
    public String add(@RequestBody TouristRoute touristRoute) {
        try {
            Date date = new Date();
            touristRoute.setCreateTime(date);
            touristRouteService.insert(touristRoute);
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
    public TouristRoute selectOne(Integer id) {
        return touristRouteService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            touristRouteService.deleteById(id);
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
    public List<TouristRoute> downExcel(){
        TouristRoute touristRoute = new TouristRoute();
        return touristRouteService.queryCondition(touristRoute);
    }


}
