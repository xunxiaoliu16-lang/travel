package com.mty.travel.mapper;


import com.mty.travel.entity.Hotel;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface HotelMapper extends MyMapper<Hotel> {

    /**
     * 通过ID查询单条数据
     */
    Hotel queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<Hotel> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<Hotel> queryCondition(Hotel hotel);

    /**
     * 新增数据
     */
    int insert(Hotel hotel);

    /**
     * 修改数据
     */
    boolean update(Hotel hotel);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
