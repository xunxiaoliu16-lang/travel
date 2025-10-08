package com.mty.travel.service;

import com.mty.travel.mapper.HotelMapper;
import com.mty.travel.entity.Hotel;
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
public class HotelService {

    @Autowired
    private HotelMapper hotelDao;


    /**
     * 通过ID查询单条数据
     */
    public Hotel queryById(Integer nid) {
       return hotelDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<Hotel> queryAllByLimit(Map mp) {
       return hotelDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(Hotel hotel) {
        return hotelDao.insert(hotel);
    }

    /**
     * 修改数据
     */
    public boolean update(Hotel hotel) {
        return hotelDao.update(hotel);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return hotelDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<Hotel> queryCondition(Hotel hotel) {
        return hotelDao.queryCondition(hotel);
    }


}
