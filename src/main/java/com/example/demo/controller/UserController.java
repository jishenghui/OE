package com.example.demo.controller;


import com.example.demo.service.IUserService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    IUserService userService;

    /**
     * 系统登陆
     * 用户通过输入用户名和密码并选择自己的角色进行登陆，系统根据登陆信息调出相应的功能模块。
     */
    @RequestMapping("/login")
    public AjaxJson login(@RequestParam String username, @RequestParam String password, @RequestParam Integer roleId, HttpServletRequest request) {
        AjaxJson login = userService.login(username, password, roleId);
        if(login.code==200){
            // 将用户信息存储到Session中，而不是请求属性中
            request.getSession().setAttribute("user", login.getData(User.class));
            System.out.println("登陆成功"+login.getData(User.class));
        }
        return login;
    }

    /**
     * 修改密码
     */
    @RequestMapping("/updatePassword")
    public AjaxJson updatePassword(@RequestParam String oldPassword, @RequestParam String newPassword, HttpServletRequest request) {
        // 从Session中获取用户信息
        return userService.updatePassword(oldPassword, newPassword, (User)request.getSession().getAttribute("user"));
    }

    /**
     * 注册
     */
    @RequestMapping("/register")
    public AjaxJson register(@RequestBody User user) {
        return userService.register(user);
    }

    /**
     * 退出登陆
     */

}