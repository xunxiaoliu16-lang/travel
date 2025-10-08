package com.mty.travel.controller;

import com.mty.travel.entity.Stars;
import com.mty.travel.entity.User;
import com.mty.travel.service.StarsService;
import com.mty.travel.util.UserBasedCollaborativeFiltering;
import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.TouristGuild;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.TouristGuildService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.*;

/**
 * @description: 旅游攻略控制层
 * @author: mty
 */
@RestController
@RequestMapping("touristGuild")
public class TouristGuildController {

    // 依赖注入
    @Autowired
    private TouristGuildService touristGuildService;
    @Autowired
    private StarsService starsService;

    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<TouristGuild> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<TouristGuild> list = touristGuildService.queryAllByLimit(mp);
        System.out.println(list+"asdasdasdasdasdasdasd");
        PageInfo<TouristGuild> pageInfo = new PageInfo<TouristGuild>(list);
        return pageInfo;
    }

    //推荐
    @PostMapping("/recommend")
    public List<TouristGuild> recommend(Model model, HttpSession session){
        String type = (String)session.getAttribute("type");
        if(type!=null && type.equals("02")){
            User user = (User)session.getAttribute("userInfo");
            if(user!=null){
                List<Stars> starsList = starsService.queryAllByLimit(new HashMap());
                Map<String, Map<String, Double>> ratings = new HashMap<>();
                if(starsList!=null && starsList.size()>0) {
                    for(Stars m : starsList) {
                        Map<String, Double> userRatings = null;
                        if(ratings.containsKey(m.getUid())) {
                            userRatings = ratings.get(m.getUid());
                        } else {
                            userRatings = new HashMap<>();
                            ratings.put(m.getUid(), userRatings);
                        }
                        if(userRatings.containsKey(m.getUid())) {
                            userRatings.put(m.getTid(), userRatings.get(m.getTid())+1.0);
                        } else {
                            userRatings.put(m.getTid(), 1.0);
                        }
                        // 用户A:  商品1：1 商品2:2 商品3:1
                        // 用户B:  商品1：2 商品2:5 商品3:1
                        // 用户C:  商品1：1 商品2:2
                    }
                }
                // 创建协同过滤对象
                UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering(ratings);
                // 为指定用户推荐物品
                String targetUser = user.getId().toString();
                int numRecommendations = 8;
                List<TouristGuild> result = new ArrayList<>();
                List<String> recommendations = filter.recommendItems(targetUser, numRecommendations);
                if(recommendations.size()>0){
                    for (String item : recommendations) {
                        TouristGuild article = touristGuildService.queryById(Integer.valueOf(item));
                        result.add(article);
                    }
                    return result;
                }else{
                    Map mp = new HashMap<>();
                    mp.put("limit",1);
                    List<TouristGuild> touristGuilds = touristGuildService.queryAllByLimit2();
                    return touristGuilds;
                }
            }else{
                Map mp = new HashMap<>();
                mp.put("limit",1);
                List<TouristGuild> touristGuilds = touristGuildService.queryAllByLimit2();
                return touristGuilds;
            }

        }else{
            Map mp = new HashMap<>();
            mp.put("limit",1);
            List<TouristGuild> touristGuilds = touristGuildService.queryAllByLimit2();
            return touristGuilds;
        }
    }


    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody TouristGuild touristGuild) {
        try {
            touristGuildService.update(touristGuild);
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
    public String add(@RequestBody TouristGuild touristGuild) {
        try {
            Date date = new Date();
            touristGuild.setCreateTime(date);
            touristGuildService.insert(touristGuild);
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
    public TouristGuild selectOne(Integer id) {
        return touristGuildService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            touristGuildService.deleteById(id);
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
    public List<TouristGuild> downExcel(){
        TouristGuild touristGuild = new TouristGuild();
        return touristGuildService.queryCondition(touristGuild);
    }


}
