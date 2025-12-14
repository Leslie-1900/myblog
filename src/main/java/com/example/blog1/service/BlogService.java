package com.example.blog1.service;

import com.example.blog1.mapper.BlogMapper;
import com.example.blog1.model.Blog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {
    @Autowired
    private BlogMapper blogMapper;

    public List<Blog> selectAll() {
        return blogMapper.selectAll();
    }

    public Blog selectById(Integer id) {
        return blogMapper.selectById(id);
    }
    
    public List<Blog> selectByUserId(Integer userId) {
        return blogMapper.selectByUserId(userId);
    }
    
    public int insert(Blog blog) {
        return blogMapper.insert(blog);
    }
    
    public int update(Blog blog) {
        return blogMapper.update(blog);
    }
    
    public int delete(Integer id) {
        return blogMapper.delete(id);
    }
}









