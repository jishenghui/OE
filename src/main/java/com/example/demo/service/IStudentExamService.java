package com.example.demo.service;

import com.example.demo.entity.StudentExam;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.vo.studentQuestionVo;

/**
 * <p>
 * 学生考试记录表 服务类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
public interface IStudentExamService extends IService<StudentExam> {

    AjaxJson saveStudent(studentQuestionVo studentExam);

    AjaxJson recordEnter(Integer examId);

    AjaxJson queryStudent(Integer examId);

    AjaxJson submit(studentQuestionVo studentExam);

    AjaxJson queryResult(Integer examId);
}
