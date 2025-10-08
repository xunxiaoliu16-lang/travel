package com.mty.travel.mapper;


import com.mty.travel.entity.SceneOrder;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface SceneOrderMapper extends MyMapper<SceneOrder> {

    /**
     * 通过ID查询单条数据
     */
    SceneOrder queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<SceneOrder> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<SceneOrder> queryCondition(SceneOrder sceneOrder);

    /**
     * 新增数据
     */
    int insert(SceneOrder sceneOrder);

    /**
     * 修改数据
     */
    boolean update(SceneOrder sceneOrder);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
