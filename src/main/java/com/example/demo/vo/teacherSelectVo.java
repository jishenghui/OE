package com.example.demo.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Title: teacherSelectVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/10 21:23
 * @description:
 */
@Data
public class teacherSelectVo {
    /**
     * 教师ID
     */
    @TableId(value = "teacher_id", type = IdType.AUTO)
    private Integer teacherId;

    /**
     * 关联用户表的用户ID
     */
    private Integer userId;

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
     * 创建时间
     */
    private LocalDateTime createTime;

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
}
