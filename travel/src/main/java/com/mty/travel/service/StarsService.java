package com.mty.travel.service;

import com.mty.travel.mapper.StarsMapper;
import com.mty.travel.entity.Stars;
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
public class StarsService {

    @Autowired
    private StarsMapper starsDao;


    /**
     * 通过ID查询单条数据
     */
    public Stars queryById(Integer nid) {
       return starsDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<Stars> queryAllByLimit(Map mp) {
       return starsDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(Stars stars) {
        return starsDao.insert(stars);
    }

    /**
     * 修改数据
     */
    public boolean update(Stars stars) {
        return starsDao.update(stars);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return starsDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<Stars> queryCondition(Stars stars) {
        return starsDao.queryCondition(stars);
    }


}
