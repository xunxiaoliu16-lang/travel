package com.mty.travel.service;

import com.mty.travel.mapper.SceneMapper;
import com.mty.travel.entity.Scene;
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
public class SceneService {

    @Autowired
    private SceneMapper sceneDao;


    /**
     * 通过ID查询单条数据
     */
    public Scene queryById(Integer nid) {
       return sceneDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<Scene> queryAllByLimit(Map mp) {
       return sceneDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(Scene scene) {
        return sceneDao.insert(scene);
    }

    /**
     * 修改数据
     */
    public boolean update(Scene scene) {
        return sceneDao.update(scene);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return sceneDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<Scene> queryCondition(Scene scene) {
        return sceneDao.queryCondition(scene);
    }


}
