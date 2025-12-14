package com.example.blog1.interceptor;

import com.example.blog1.constant.SecurityConstant;
import com.example.blog1.model.User;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 权限拦截器，用于控制用户访问权限
 */
public class PermissionInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestUri = request.getRequestURI();
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);

        // 1. 公开访问的资源：登录页面、登录验证、博客列表和博客详情
        if (requestUri.contains("/user/login") || requestUri.equals("/blog") || requestUri.equals("/") || requestUri.matches("/blog/\\d+")) {
            return true;
        }
        
        // 2. 游客访问非公开资源：重定向到登录页面并添加提示消息
        if (currentUser == null) {
            // 用户未登录，添加提示消息并重定向到登录页面
            session.setAttribute("errorMessage", "请先登录解锁更多权限哦");
            response.sendRedirect("/user/login");
            return false;
        }

        // 3. 管理员才能访问的资源：用户管理相关操作
        if (requestUri.startsWith("/user") && !SecurityConstant.ROLE_ADMIN.equals(currentUser.getRole())) {
            // 非管理员用户访问用户管理页面，添加提示消息并重定向到博客列表页
            session.setAttribute("errorMessage", "您没有权限访问该页面，请联系管理员");
            response.sendRedirect("/blog");
            return false;
        }

        // 4. 新增博客：普通用户和管理员都可以访问
        // 5. 博客详情：普通用户和管理员都可以访问
        // 6. 博客编辑和删除：需要进一步的权限检查（在控制器中实现）
        
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // 在请求处理之后，视图渲染之前执行
        // 可以在这里添加公共模型数据，如当前登录用户信息
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute(SecurityConstant.CURRENT_USER);
        if (modelAndView != null) {
            modelAndView.addObject("currentUser", currentUser);
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 在视图渲染完成后执行
    }
}
