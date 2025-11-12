package com.example.demo.service;

import com.example.demo.entity.Student;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.User;
import com.example.demo.utils.AjaxJson;
import com.example.demo.vo.studentAddVo;
import com.example.demo.vo.studentSelectVo;

import java.util.List;

/**
 * <p>
 * 学生信息表 服务类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
public interface IStudentService extends IService<Student> {

    List<studentSelectVo> queryList();

    studentSelectVo queryById(Integer id);

    Student getByUserId(Integer userId);

//    AjaxJson add(studentAddVo student,Integer userId);
}
