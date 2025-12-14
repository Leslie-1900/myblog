package com.example.blog1.mapper;

import com.example.blog1.model.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    // 根据ID查询用户
    User selectById(Integer id);
    
    // 根据用户名查询用户
    User selectByUserName(String userName);
    
    // 查询所有用户
    List<User> selectAll();
    
    // 插入用户
    int insert(User user);
    
    // 更新用户信息
    int update(User user);
    
    // 删除用户
    int delete(Integer id);
}