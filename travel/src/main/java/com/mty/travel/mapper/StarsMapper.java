package com.mty.travel.mapper;


import com.mty.travel.entity.Stars;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface StarsMapper extends MyMapper<Stars> {

    /**
     * 通过ID查询单条数据
     */
    Stars queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<Stars> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<Stars> queryCondition(Stars stars);

    /**
     * 新增数据
     */
    int insert(Stars stars);

    /**
     * 修改数据
     */
    boolean update(Stars stars);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
