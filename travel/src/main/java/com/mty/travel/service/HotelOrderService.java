package com.mty.travel.service;

import com.mty.travel.mapper.HotelOrderMapper;
import com.mty.travel.entity.HotelOrder;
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
public class HotelOrderService {

    @Autowired
    private HotelOrderMapper hotelOrderDao;


    /**
     * 通过ID查询单条数据
     */
    public HotelOrder queryById(Integer nid) {
       return hotelOrderDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<HotelOrder> queryAllByLimit(Map mp) {
       return hotelOrderDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(HotelOrder hotelOrder) {
        return hotelOrderDao.insert(hotelOrder);
    }

    /**
     * 修改数据
     */
    public boolean update(HotelOrder hotelOrder) {
        return hotelOrderDao.update(hotelOrder);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return hotelOrderDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<HotelOrder> queryCondition(HotelOrder hotelOrder) {
        return hotelOrderDao.queryCondition(hotelOrder);
    }


    /**
     * 更改支付状态
     * */
    public Integer updatePayStatus(Integer id, Integer payStatus, String name) {
        return hotelOrderDao.updatePayStatus(id, payStatus, name);
    }
}
