package com.mty.travel.controller;

import com.mty.travel.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.User;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

/**
 * @description: 用户控制层
 * @author: mty
 */
@RestController
@RequestMapping("user")
public class UserController {

    // 依赖注入
    @Autowired
    private UserService userService;


    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<User> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<User> list = userService.queryAllByLimit(mp);
        PageInfo<User> pageInfo = new PageInfo<User>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody User user) {
        try {
            List<User> users = userService.queryCondition(new User());
            for(int i=0;i<users.size();i++){
                if(user.getUsername().equals(users.get(i).getUsername()) && !users.get(i).getId().equals(user.getId())){
                    return "202";
                }
            }
            userService.update(user);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }


    /**
     * 修改
     */
    @RequestMapping("editInfo")
    public Result editInfo(@RequestBody User user) {
        Result result = new Result();
        try {
            List<User> users = userService.queryCondition(new User());
            for(int i=0;i<users.size();i++){
                if(user.getUsername().equals(users.get(i).getUsername()) && !users.get(i).getId().equals(user.getId())){
                    result.setCode(202);
                    result.setMsg("用户名重复，请重试");
                    return result;
                }
            }
            if(user.getPasswords()!=null && !user.getPasswords().equals("")){
                user.setPassword(user.getPasswords());
            }
            userService.update(user);
            User user1 = userService.queryById(user.getId());
            result.setCode(200);
            result.setData(user1);
            result.setMsg("修改成功");
            return result;
        }catch (Exception e){
            e.printStackTrace();
            result.setCode(201);
            result.setMsg("系统错误");
            return result;
        }
    }

    /**
     * 新增
     */
    @RequestMapping("add")
    public String add(@RequestBody User user) {
        try {
            List<User> users = userService.queryCondition(new User());
            for(int i=0;i<users.size();i++){
                if(user.getUsername().equals(users.get(i).getUsername())){
                    return "202";
                }
            }
            Date date = new Date();
            user.setCreateTime(date);
            userService.insert(user);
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
    public User selectOne(Integer id) {
        return userService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            userService.deleteById(id);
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
    public List<User> downExcel(){
        User user = new User();
        return userService.queryCondition(user);
    }


}
