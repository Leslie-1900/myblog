package com.example.blog1.controller;

import com.example.blog1.model.User;
import com.example.blog1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 用户列表页
    @GetMapping
    public String userList(Model model) {
        List<User> users = userService.selectAll();
        model.addAttribute("users", users);
        return "user/list";
    }

    // 查看用户详情
    @GetMapping("/{id}")
    public String userDetail(@PathVariable Integer id, Model model) {
        User user = userService.selectById(id);
        if (user == null) {
            model.addAttribute("error", "用户不存在");
            return "user/list";
        }
        model.addAttribute("user", user);
        return "user/detail";
    }

    // 跳转到新增用户页面
    @GetMapping("/add")
    public String userAdd() {
        return "user/add";
    }

    // 新增用户
    @PostMapping
    public String userSave(@ModelAttribute User user) {
        user.setCreateTime(new Date());
        user.setDeleteFlag((byte) 0);
        userService.insert(user);
        return "redirect:/user";
    }

    // 跳转到编辑用户页面
    @GetMapping("/edit/{id}")
    public String userEdit(@PathVariable Integer id, Model model) {
        User user = userService.selectById(id);
        model.addAttribute("user", user);
        return "user/edit";
    }

    // 更新用户信息
    @PutMapping("/{id}")
    public String userUpdate(@PathVariable Integer id, @ModelAttribute User user) {
        user.setId(id);
        userService.update(user);
        return "redirect:/user";
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public String userDelete(@PathVariable Integer id) {
        userService.delete(id);
        return "redirect:/user";
    }

    // 跳转到登录页面
    @GetMapping("/login")
    public String loginPage() {
        return "user/login";
    }

    // 登录验证
    @PostMapping("/login")
    public String login(@RequestParam String userName, @RequestParam String passWord, Model model, HttpSession session) {
        User user = userService.selectByUsername(userName);
        if (user != null && user.getPassWord().equals(passWord)) {
            // 登录成功，将用户信息存储到会话中并清除错误消息
            session.setAttribute("currentUser", user);
            session.removeAttribute("errorMessage");
            return "redirect:/blog";
        } else {
            // 登录失败
            model.addAttribute("error", "用户名或密码错误");
            return "user/login";
        }
    }
}
