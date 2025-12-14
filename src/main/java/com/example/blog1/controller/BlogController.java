package com.example.blog1.controller;

import com.example.blog1.constant.SecurityConstant;
import com.example.blog1.model.Blog;
import com.example.blog1.model.User;
import com.example.blog1.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/blog")
public class BlogController {

    @Autowired
    private BlogService blogService;

    // 博客列表页
    @GetMapping
    public String blogList(Model model) {
        List<Blog> blogs = blogService.selectAll();
        model.addAttribute("blogs", blogs);
        return "blog/list";
    }

    // 查看博客详情
    @GetMapping("/{id}")
    public String blogDetail(@PathVariable Integer id, Model model) {
        Blog blog = blogService.selectById(id);
        model.addAttribute("blog", blog);
        return "blog/detail";
    }

    // 跳转到新增博客页面
    @GetMapping("/add")
    public String blogAdd() {
        return "blog/add";
    }

    // 新增博客
    @PostMapping
    public String blogSave(@ModelAttribute Blog blog, HttpSession session) {
        blog.setCreateTime(new Date());
        blog.setDeleteFlag(0);
        // 从会话中获取当前登录用户
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);
        if (currentUser != null) {
            blog.setUserId(currentUser.getId());
        }
        blogService.insert(blog);
        return "redirect:/blog";
    }

    // 跳转到编辑博客页面
    @GetMapping("/edit/{id}")
    public String blogEdit(@PathVariable Integer id, Model model, HttpSession session) {
        Blog blog = blogService.selectById(id);
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);
        
        // 检查权限：只有博客作者或管理员才能编辑
        if (!SecurityConstant.ROLE_ADMIN.equals(currentUser.getRole()) && !blog.getUserId().equals(currentUser.getId())) {
            session.setAttribute("errorMessage", "您没有权限编辑此博客");
            return "redirect:/blog";
        }
        
        model.addAttribute("blog", blog);
        return "blog/edit";
    }

    // 更新博客
    @PutMapping("/{id}")
    public String blogUpdate(@PathVariable Integer id, @ModelAttribute Blog blog, HttpSession session) {
        Blog existingBlog = blogService.selectById(id);
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);
        
        // 检查权限：只有博客作者或管理员才能更新
        if (!SecurityConstant.ROLE_ADMIN.equals(currentUser.getRole()) && !existingBlog.getUserId().equals(currentUser.getId())) {
            session.setAttribute("errorMessage", "您没有权限更新此博客");
            return "redirect:/blog";
        }
        
        blog.setId(id);
        blogService.update(blog);
        return "redirect:/blog";
    }

    // 删除博客
    @DeleteMapping("/{id}")
    public String blogDelete(@PathVariable Integer id, HttpSession session) {
        Blog blog = blogService.selectById(id);
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);
        
        // 检查权限：只有博客作者或管理员才能删除
        if (!SecurityConstant.ROLE_ADMIN.equals(currentUser.getRole()) && !blog.getUserId().equals(currentUser.getId())) {
            session.setAttribute("errorMessage", "您没有权限删除此博客");
            return "redirect:/blog";
        }
        
        blogService.delete(id);
        return "redirect:/blog";
    }
}