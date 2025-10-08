package com.mty.travel.mapper;


import com.mty.travel.entity.TouristGuild;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface TouristGuildMapper extends MyMapper<TouristGuild> {

    /**
     * 通过ID查询单条数据
     */
    TouristGuild queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<TouristGuild> queryAllByLimit(Map mp);
    List<TouristGuild> queryAllByLimit2();
    /**
     * 通过实体作为筛选条件查询
     */
    List<TouristGuild> queryCondition(TouristGuild touristGuild);

    /**
     * 新增数据
     */
    int insert(TouristGuild touristGuild);

    /**
     * 修改数据
     */
    boolean update(TouristGuild touristGuild);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
