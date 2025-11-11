package com.example.demo.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @Title: studentSelectVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/10 16:56
 * @description:
 */

@Data
public class studentSelectVo {
    private Integer studentId;


    /**
     * 用户名（登录账号）
     */
    private String username;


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

    /**
     * 班级ID（关联class表）
     */
    private Integer classId;

    /**
     * 学号
     */
    private String studentNo;


    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 入学时间
     */
    private LocalDate enrollmentDate;

}
