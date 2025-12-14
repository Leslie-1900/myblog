package com.example.blog1.service;

import com.example.blog1.mapper.UserMapper;
import com.example.blog1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    
    public User selectById(Integer id){
        return userMapper.selectById(id);
    }
    
    public User selectByUsername(String username){
        return userMapper.selectByUserName(username);
    }
    
    public List<User> selectAll(){
        return userMapper.selectAll();
    }
    
    public int insert(User user){
        return userMapper.insert(user);
    }
    
    public int update(User user){
        return userMapper.update(user);
    }
    
    public int delete(Integer id){
        return userMapper.delete(id);
    }
}
