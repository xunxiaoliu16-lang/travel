package com.mty.travel.service;

import com.mty.travel.mapper.TouristGuildMapper;
import com.mty.travel.entity.TouristGuild;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

/**
 * Service接口实现类
 * @author: mty
 */
@Service
@Transactional
public class TouristGuildService {

    @Autowired
    private TouristGuildMapper touristGuildDao;


    /**
     * 通过ID查询单条数据
     */
    public TouristGuild queryById(Integer nid) {
       return touristGuildDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<TouristGuild> queryAllByLimit(Map mp) {
       return touristGuildDao.queryAllByLimit(mp);
    }

    public List<TouristGuild> queryAllByLimit2() {
        return touristGuildDao.queryAllByLimit2();
    }

    /**
     * 新增数据
     */
    public int insert(TouristGuild touristGuild) {
        return touristGuildDao.insert(touristGuild);
    }

    /**
     * 修改数据
     */
    public boolean update(TouristGuild touristGuild) {
        return touristGuildDao.update(touristGuild);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return touristGuildDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<TouristGuild> queryCondition(TouristGuild touristGuild) {
        return touristGuildDao.queryCondition(touristGuild);
    }


}
