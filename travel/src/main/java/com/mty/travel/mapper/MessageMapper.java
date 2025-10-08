package com.mty.travel.mapper;


import com.mty.travel.entity.Message;
import com.mty.travel.util.MyMapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * DAO层接口
 * @author: mty
 */
public interface MessageMapper extends MyMapper<Message> {

    /**
     * 通过ID查询单条数据
     */
    Message queryById(Integer nid);

    /**
     * 分页查询数据
     */
    List<Message> queryAllByLimit(Map mp);

    /**
     * 通过实体作为筛选条件查询
     */
    List<Message> queryCondition(Message message);

    /**
     * 新增数据
     */
    int insert(Message message);

    /**
     * 修改数据
     */
    boolean update(Message message);

    /**
     * 通过主键删除数据
     */
    int deleteById(Integer id);

}
