package com.mty.travel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.Stars;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.StarsService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.*;

/**
 * @description: 收藏控制层
 * @author: mty
 */
@RestController
@RequestMapping("stars")
public class StarsController {

    // 依赖注入
    @Autowired
    private StarsService starsService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<Stars> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<Stars> list = starsService.queryAllByLimit(mp);
        PageInfo<Stars> pageInfo = new PageInfo<Stars>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody Stars stars) {
        try {
            starsService.update(stars);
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
    public String add(@RequestBody Stars stars) {
        try {
            Date date = new Date();
            stars.setCreateTime(date);
            starsService.insert(stars);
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
    public Stars selectOne(Integer id) {
        return starsService.queryById(id);
    }


    /**
     * 判端是否已经收藏
     */
    @GetMapping("isStar")
    public List<Stars> isStar(String tid,String uid) {
        List<Stars> starsList = new ArrayList<>();
        try {
            Stars stars = new Stars();
            stars.setTid(tid);
            stars.setUid(uid);
            starsList = starsService.queryCondition(stars);
            return starsList;
        }catch (Exception e){
            e.printStackTrace();
            return starsList;
        }
    }

    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            starsService.deleteById(id);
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
    public List<Stars> downExcel(){
        Stars stars = new Stars();
        return starsService.queryCondition(stars);
    }


}
