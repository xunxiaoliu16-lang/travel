package com.mty.travel.service;

import com.mty.travel.mapper.SceneOrderMapper;
import com.mty.travel.entity.SceneOrder;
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
public class SceneOrderService {

    @Autowired
    private SceneOrderMapper sceneOrderDao;


    /**
     * 通过ID查询单条数据
     */
    public SceneOrder queryById(Integer nid) {
       return sceneOrderDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<SceneOrder> queryAllByLimit(Map mp) {
       return sceneOrderDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(SceneOrder sceneOrder) {
        return sceneOrderDao.insert(sceneOrder);
    }

    /**
     * 修改数据
     */
    public boolean update(SceneOrder sceneOrder) {
        return sceneOrderDao.update(sceneOrder);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return sceneOrderDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<SceneOrder> queryCondition(SceneOrder sceneOrder) {
        return sceneOrderDao.queryCondition(sceneOrder);
    }


}
