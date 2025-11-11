package com.example.demo.vo;

import lombok.Data;

/**
 * @Title: teachAddVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/10 20:53
 * @description:
 */
@Data
public class teacherAddVo {


    /**
     * 教师编号
     */
    private String teacherNo;

    /**
     * 职称（如：讲师、教授）
     */
    private String title;

    /**
     * 所属部门
     */
    private String department;

    /**
     * 用户名（登录账号）
     */
    private String username;

    /**
     * 密码（加密存储）
     */
    private String password;

    /**
     * 角色ID（关联role表）
     */
    private Integer roleId;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 性别
     */
    private String gender;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

}
