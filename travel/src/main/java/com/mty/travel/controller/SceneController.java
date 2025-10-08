package com.mty.travel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.Scene;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.SceneService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

/**
 * @description: 景点推荐控制层
 * @author: mty
 */
@RestController
@RequestMapping("scene")
public class SceneController {

    // 依赖注入
    @Autowired
    private SceneService sceneService;

    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<Scene> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<Scene> list = sceneService.queryAllByLimit(mp);
        PageInfo<Scene> pageInfo = new PageInfo<Scene>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody Scene scene) {
        try {
            sceneService.update(scene);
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
    public String add(@RequestBody Scene scene) {
        try {
            Date date = new Date();
            scene.setCreateTime(date);
            sceneService.insert(scene);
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
    public Scene selectOne(Integer id) {
        return sceneService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            sceneService.deleteById(id);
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
    public List<Scene> downExcel(){
        Scene scene = new Scene();
        return sceneService.queryCondition(scene);
    }


}
