package com.example.demo.vo;

import lombok.Data;

import java.time.LocalDate;

/**
 * @Title: studentAddVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/10 20:09
 * @description:
 */
@Data
public class studentAddVo {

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
     * 班级ID（关联class表）
     */
    private Integer classId;

    /**
     * 学号
     */
    private String studentNo;

    /**
     * 入学日期
     */
    private LocalDate enrollmentDate;


    // 非必要字段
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
