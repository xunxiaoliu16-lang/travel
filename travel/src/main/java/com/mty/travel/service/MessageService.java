package com.mty.travel.service;

import com.mty.travel.mapper.MessageMapper;
import com.mty.travel.entity.Message;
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
public class MessageService {

    @Autowired
    private MessageMapper messageDao;


    /**
     * 通过ID查询单条数据
     */
    public Message queryById(Integer nid) {
       return messageDao.queryById(nid);
    }

    /**
     * 分页查询
     */
    public List<Message> queryAllByLimit(Map mp) {
       return messageDao.queryAllByLimit(mp);
    }

    /**
     * 新增数据
     */
    public int insert(Message message) {
        return messageDao.insert(message);
    }

    /**
     * 修改数据
     */
    public boolean update(Message message) {
        return messageDao.update(message);
    }

    /**
     * 通过主键删除数据
     */
    public boolean deleteById(Integer id) {
        return messageDao.deleteById(id) > 0;
    }

    /**
     * 根据条件查询
     */
    public List<Message> queryCondition(Message message) {
        return messageDao.queryCondition(message);
    }


}
