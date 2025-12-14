package com.example.blog1.mapper;

import com.example.blog1.model.Blog;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BlogMapper {
    // 根据ID查询博客
    Blog selectById(Integer id);
    
    // 查询所有博客
    List<Blog> selectAll();
    
    // 根据用户ID查询博客
    List<Blog> selectByUserId(Integer userId);
    
    // 插入博客
    int insert(Blog blog);
    
    // 更新博客信息
    int update(Blog blog);
    
    // 删除博客
    int delete(Integer id);
}