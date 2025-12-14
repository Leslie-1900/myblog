package com.example.blog1.mapper;

import com.example.blog1.model.Blog;
import com.example.blog1.service.BlogService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class BlogMapperTest {
    @Autowired
    private BlogService blogService;

    @Test
    void selectAll() {
        List<Blog> blogs = blogService.selectAll();
        System.out.println(blogs.toString());
    }

    @Test
    void selectById() {
        System.out.println(blogService.selectById(2).toString());
    }

    @Test
    void insert() {
        Blog blog = new Blog();
        blog.setTitle("测试");
        blog.setContent("测试正文");
        blog.setUserId(1);
        System.out.println(blogService.insert(blog));
    }

    @Test
    void update() {
        Blog blog = new Blog();
        blog.setTitle("测试更新");
        blog.setId(1);
        System.out.println(blogService.update(blog));
    }
    
    @Test
    void delete() {
        System.out.println(blogService.delete(1));
    }
}