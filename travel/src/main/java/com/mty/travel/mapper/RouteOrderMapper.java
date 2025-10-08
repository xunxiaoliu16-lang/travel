package com.mty.travel.mapper;


import com.mty.travel.entity.RouteOrder;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface RouteOrderMapper extends MyMapper<RouteOrder> {

    /**
     * 通过ID查询单条数据
     */
    RouteOrder queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<RouteOrder> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<RouteOrder> queryCondition(RouteOrder routeOrder);

    /**
     * 新增数据
     */
    int insert(RouteOrder routeOrder);

    /**
     * 修改数据
     */
    boolean update(RouteOrder routeOrder);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

    /**
     * 修改支付状态
     * */
    int updatePayStatus(@Param("id") Integer id, @Param("payStatus")Integer payStatus);

}
