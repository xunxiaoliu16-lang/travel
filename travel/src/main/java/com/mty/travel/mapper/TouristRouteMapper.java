package com.mty.travel.mapper;


import com.mty.travel.entity.TouristRoute;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface TouristRouteMapper extends MyMapper<TouristRoute> {

    /**
     * 通过ID查询单条数据
     */
    TouristRoute queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<TouristRoute> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<TouristRoute> queryCondition(TouristRoute touristRoute);

    /**
     * 新增数据
     */
    int insert(TouristRoute touristRoute);

    /**
     * 修改数据
     */
    boolean update(TouristRoute touristRoute);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
