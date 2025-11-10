package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.QuestionBank;
import com.example.demo.entity.Teacher;
import com.example.demo.mapper.QuestionBankMapper;
import com.example.demo.service.IQuestionBankService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.service.ITeacherService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 题库表 服务实现类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Service
public class QuestionBankServiceImpl extends ServiceImpl<QuestionBankMapper, QuestionBank> implements IQuestionBankService {

    @Autowired
    ITeacherService teacherService;

    @Override
    public AjaxJson updataTeacherId(QuestionBank questionBank, Integer userId) {
        Teacher teacher=teacherService.getByUserId(userId);
        Integer teacherId = teacher.getTeacherId();
        QuestionBank teacher_questionBank = this.getOne(new QueryWrapper<QuestionBank>().eq("teacher_id", teacherId).eq("question_id", questionBank.getQuestionId()));
        if(teacher_questionBank==null){
            return this.updateById(questionBank)?AjaxJson.getSuccess("修改成功"):AjaxJson.getError("修改失败");
        }
        return AjaxJson.getError("更新成功");
    }
}
