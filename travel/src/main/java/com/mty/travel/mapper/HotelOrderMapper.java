package com.mty.travel.mapper;


import com.mty.travel.entity.HotelOrder;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface HotelOrderMapper extends MyMapper<HotelOrder> {

    /**
     * 通过ID查询单条数据
     */
    HotelOrder queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<HotelOrder> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<HotelOrder> queryCondition(HotelOrder hotelOrder);

    /**
     * 新增数据
     */
    int insert(HotelOrder hotelOrder);

    /**
     * 修改数据
     */
    boolean update(HotelOrder hotelOrder);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

    /**
     * 修改支付状态
     * */
    int updatePayStatus(@Param("id") Integer id, @Param("payStatus")Integer payStatus, @Param("name") String name);

}
