package com.mty.travel.mapper;


import com.mty.travel.entity.Scene;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface SceneMapper extends MyMapper<Scene> {

    /**
     * 通过ID查询单条数据
     */
    Scene queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<Scene> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<Scene> queryCondition(Scene scene);

    /**
     * 新增数据
     */
    int insert(Scene scene);

    /**
     * 修改数据
     */
    boolean update(Scene scene);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
