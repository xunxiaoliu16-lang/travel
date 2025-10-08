package com.mty.travel.service;

import com.mty.travel.mapper.TouristRouteMapper;
import com.mty.travel.entity.TouristRoute;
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
public class TouristRouteService {

    @Autowired
    private TouristRouteMapper touristRouteDao;


    /**
     * 通过ID查询单条数据
     */
    public TouristRoute queryById(Integer nid) {
       return touristRouteDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<TouristRoute> queryAllByLimit(Map mp) {
       return touristRouteDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(TouristRoute touristRoute) {
        return touristRouteDao.insert(touristRoute);
    }

    /**
     * 修改数据
     */
    public boolean update(TouristRoute touristRoute) {
        return touristRouteDao.update(touristRoute);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return touristRouteDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<TouristRoute> queryCondition(TouristRoute touristRoute) {
        return touristRouteDao.queryCondition(touristRoute);
    }


}
