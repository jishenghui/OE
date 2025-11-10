package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.IUserService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.utils.BCryptUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author
 * @since 2025-11-10
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Override
    public AjaxJson login(String username, String password, Integer roleId) {
        User user = this.getOne(new QueryWrapper<User>().eq("username", username).eq("role_id", roleId));
        if(user == null){
            return AjaxJson.getError("对应用户不存在");
        }else if (!BCryptUtil.matches(password, user.getPassword())){
            return AjaxJson.getError("密码错误");
        }
        user.setPassword("");
        return AjaxJson.getSuccessData(user);
    }

    @Override
    public AjaxJson updatePassword(String oldPassword, String newPassword, User user) {
        if(!BCryptUtil.matches(oldPassword, this.getOne(new QueryWrapper<User>().eq("user_id", user.getUserId())).getPassword())){
            return AjaxJson.getError("旧密码错误");
        }else{
            user.setPassword(BCryptUtil.encode(newPassword));
            return this.updateById(user) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
        }
    }

    @Override
    public AjaxJson register(User user) {
        //检验username、password、roleId、realName不能为空
        if(user.getUsername() == null || user.getPassword() == null || user.getRoleId() == null || user.getRealName() == null){
            return AjaxJson.getError("参数不能为空");
        }
        if(this.getOne(new QueryWrapper<User>().eq("username", user.getUsername())) != null){
            return AjaxJson.getError("用户名已存在");
        }
        user.setPassword(BCryptUtil.encode(user.getPassword()));
        return this.save(user) ? AjaxJson.getSuccess("注册成功") : AjaxJson.getError("注册失败");
    }
}
