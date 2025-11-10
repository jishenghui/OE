package com.example.demo.service;

import com.example.demo.entity.Teacher;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.utils.AjaxJson;

/**
 * <p>
 * 教师信息表 服务类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
public interface ITeacherService extends IService<Teacher> {

    AjaxJson deleteByTeacherNo(String teacherNo);

    Teacher listByTeacherNo(String teacherNo);

    Teacher getByUserId(Integer userId);
}
