package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.Exam;
import com.example.demo.entity.ExamQuestion;
import com.example.demo.entity.QuestionBank;
import com.example.demo.mapper.ExamMapper;
import com.example.demo.service.ICourseService;
import com.example.demo.service.IExamQuestionService;
import com.example.demo.service.IExamService;
import com.example.demo.service.IQuestionBankService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.vo.examAddVo;
import com.example.demo.vo.examVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 考试表 服务实现类
 * </p>
 *
 * @author
 * @since 2025-11-10
 */
@Service
public class ExamServiceImpl extends ServiceImpl<ExamMapper, Exam> implements IExamService {

    @Autowired
    IQuestionBankService questionBankService;

    @Autowired
    IExamQuestionService examQuestionService;

    @Autowired
    ICourseService courseService;

    //TODO 大连查，做缓存......是不是应该把会变的考试状态剔除呢
    @Override
    public AjaxJson getByTeacherId(Integer teacherId) {
        List<examVo> list = this.list(new QueryWrapper<Exam>().eq("teacher_id", teacherId)).stream().map(exam -> {
            examVo examVo = new examVo();
            examVo.setExamId(exam.getExamId());
            examVo.setExamName(exam.getExamName());
            examVo.setCourseId(exam.getCourseId());
            examVo.setCourseName(courseService.getById(exam.getCourseId()).getCourseName());
            examVo.setStartTime(exam.getStartTime());
            examVo.setEndTime(exam.getEndTime());
            examVo.setTotalScore(exam.getTotalScore());
            examVo.setExamDuration(exam.getExamDuration());
            examVo.setDescription(exam.getDescription());
            examVo.setStatus(exam.getStatus());
            //依据考试id找考试关联然后找到题目
            List<examVo.questionVo> examId = examQuestionService.list(new QueryWrapper<ExamQuestion>().eq("exam_id", exam.getExamId())).stream().map(examQuestion -> {
                examVo.questionVo questionVo = new examVo.questionVo();
                questionVo.setScore(examQuestion.getScore());
                //依据题目id获取题目
                QuestionBank questionBank = questionBankService.getById(examQuestion.getQuestionId());
                questionVo.setDifficulty(questionBank.getDifficulty());
                questionVo.setQuestionContent(questionBank.getQuestionContent());
                questionVo.setTypeId(questionBank.getTypeId());
                questionVo.setOptionA(questionBank.getOptionA());
                questionVo.setOptionB(questionBank.getOptionB());
                questionVo.setOptionC(questionBank.getOptionC());
                questionVo.setOptionD(questionBank.getOptionD());
                questionVo.setCorrectAnswer(questionBank.getCorrectAnswer());
                return questionVo;
            }).toList();
            examVo.setQuestionList(examId);
            return examVo;
        }).toList();
        return AjaxJson.getPageData((long) list.size(), list);
    }

    @Override
    public AjaxJson updataByExamAddVo(examAddVo examAddVo) {
        this.remove(new QueryWrapper<Exam>().eq("exam_id", examAddVo.getExamId()));
        examQuestionService.remove(new QueryWrapper<ExamQuestion>().eq("exam_id", examAddVo.getExamId()));
        return saveExam(examAddVo);
    }

    private AjaxJson saveExam(examAddVo examAddVo) {
        Exam exam = new Exam();
        exam.setTeacherId(examAddVo.getTeacherId());
        exam.setCourseId(examAddVo.getCourseId());
        exam.setExamName(examAddVo.getExamName());
        exam.setStartTime(examAddVo.getStartTime());
        exam.setEndTime(examAddVo.getEndTime());
        exam.setTotalScore(examAddVo.getTotalScore());
        exam.setExamDuration(examAddVo.getExamDuration());
        exam.setDescription(examAddVo.getDescription());
        boolean save = this.save(exam);
        if (!save) {
            return AjaxJson.getError("保存失败");
        }
        List<ExamQuestion> list = examAddVo.getQuestionList().stream().map(questionVo -> {
            ExamQuestion examQuestion = new ExamQuestion();
            examQuestion.setExamId(exam.getExamId());
            examQuestion.setScore(questionVo.getScore());
            examQuestion.setQuestionId(questionVo.getQuestionId());
            return examQuestion;
        }).toList();
        boolean save1 = examQuestionService.saveBatch(list);
        if (!save1) {
            return AjaxJson.getError("保存失败");
        } else {
            return AjaxJson.getSuccess("保存成功");
        }
    }

    @Override
    public AjaxJson saveByExamAddVo(examAddVo examAddVo) {
        return saveExam(examAddVo);
    }
}
