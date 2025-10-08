package com.mty.travel.service;

import com.mty.travel.mapper.RouteOrderMapper;
import com.mty.travel.entity.RouteOrder;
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
public class RouteOrderService {

    @Autowired
    private RouteOrderMapper routeOrderDao;

    /**
     * 通过ID查询单条数据
     */
    public RouteOrder queryById(Integer nid) {
       return routeOrderDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<RouteOrder> queryAllByLimit(Map mp) {
       return routeOrderDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(RouteOrder routeOrder) {
        return routeOrderDao.insert(routeOrder);
    }

    /**
     * 修改数据
     */
    public boolean update(RouteOrder routeOrder) {
        return routeOrderDao.update(routeOrder);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return routeOrderDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<RouteOrder> queryCondition(RouteOrder routeOrder) {
        return routeOrderDao.queryCondition(routeOrder);
    }

    /**
     * 更改支付状态
     * */
    public Integer updatePayStatus(Integer id, Integer payStatus) {
        return routeOrderDao.updatePayStatus(id, payStatus);
    }

}
